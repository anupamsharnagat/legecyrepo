package com.jstock.servlet;

import com.jstock.db.DBUtil;
import com.jstock.model.Invoice;
import com.jstock.model.InvoiceItem;
import com.jstock.model.Product;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/invoices")
public class InvoiceServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("create".equals(action)) {
            List<Product> products = new ArrayList<>();
            try (Connection conn = DBUtil.getConnection();
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM Products WHERE stock > 0")) {
                while (rs.next()) {
                    products.add(new Product(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("stock"),
                            rs.getDouble("price")));
                }
            } catch (SQLException e) {
                throw new ServletException(e);
            }
            req.setAttribute("products", products);
            req.getRequestDispatcher("/views/create_invoice.jsp").forward(req, resp);
        } else {
            List<Invoice> invoices = new ArrayList<>();
            try (Connection conn = DBUtil.getConnection();
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM Invoices ORDER BY invoice_date DESC")) {
                while (rs.next()) {
                    Invoice inv = new Invoice();
                    inv.setId(rs.getInt("id"));
                    inv.setCustomerName(rs.getString("customer_name"));
                    inv.setInvoiceDate(rs.getTimestamp("invoice_date"));
                    invoices.add(inv);
                }
            } catch (SQLException e) {
                throw new ServletException(e);
            }
            req.setAttribute("invoices", invoices);
            req.getRequestDispatcher("/views/invoice_history.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String customerName = req.getParameter("customerName");
        String[] productIds = req.getParameterValues("productId");
        String[] quantities = req.getParameterValues("quantity");

        if (productIds == null || customerName == null || customerName.isEmpty()) {
            resp.sendRedirect("invoices?action=create&error=MissingData");
            return;
        }

        Connection conn = null;
        try {
            conn = DBUtil.getConnection();
            conn.setAutoCommit(false); // Start transaction

            // 1. Create Invoice
            PreparedStatement psInv = conn.prepareStatement("INSERT INTO Invoices (customer_name) VALUES (?)",
                    Statement.RETURN_GENERATED_KEYS);
            psInv.setString(1, customerName);
            psInv.executeUpdate();
            ResultSet rsKeys = psInv.getGeneratedKeys();
            int invoiceId = -1;
            if (rsKeys.next()) {
                invoiceId = rsKeys.getInt(1);
            }

            // 2. Add Items & UPDATE STOCK (Legacy Logic - Tight Coupling)
            PreparedStatement psItem = conn.prepareStatement(
                    "INSERT INTO InvoiceItems (invoice_id, product_id, quantity, price) VALUES (?, ?, ?, ?)");
            PreparedStatement psUpdateStock = conn
                    .prepareStatement("UPDATE Products SET stock = stock - ? WHERE id = ?");

            for (int i = 0; i < productIds.length; i++) {
                int pid = Integer.parseInt(productIds[i]);
                int qty = Integer.parseInt(quantities[i]);
                if (qty <= 0)
                    continue;

                // Get current price for snapshot
                double price = 0;
                try (PreparedStatement psPrice = conn.prepareStatement("SELECT price FROM Products WHERE id = ?")) {
                    psPrice.setInt(1, pid);
                    ResultSet rsPrice = psPrice.executeQuery();
                    if (rsPrice.next())
                        price = rsPrice.getDouble("price");
                }

                // Insert Item
                psItem.setInt(1, invoiceId);
                psItem.setInt(2, pid);
                psItem.setInt(3, qty);
                psItem.setDouble(4, price);
                psItem.executeUpdate();

                // Update Stock directly
                psUpdateStock.setInt(1, qty);
                psUpdateStock.setInt(2, pid);
                psUpdateStock.executeUpdate();
            }

            conn.commit();
            resp.sendRedirect("invoices");

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw new ServletException(e);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
