package com.jstock.servlet;

import com.jstock.db.DBUtil;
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

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("add".equals(action)) {
            req.getRequestDispatcher("/views/add_item.jsp").forward(req, resp);
        } else {
            List<Product> products = new ArrayList<>();
            try (Connection conn = DBUtil.getConnection();
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM Products")) {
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
            req.getRequestDispatcher("/views/inventory_list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        int stock = Integer.parseInt(req.getParameter("stock"));
        double price = Double.parseDouble(req.getParameter("price"));

        try (Connection conn = DBUtil.getConnection();
                PreparedStatement pstmt = conn
                        .prepareStatement("INSERT INTO Products (name, stock, price) VALUES (?, ?, ?)")) {
            pstmt.setString(1, name);
            pstmt.setInt(2, stock);
            pstmt.setDouble(3, price);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        resp.sendRedirect("products");
    }
}
