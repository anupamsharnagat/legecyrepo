package com.jstock.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBUtil {
    private static final String URL = "jdbc:h2:mem:jstockdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASS = "";

    static {
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void initDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS Products (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(255), " +
                    "stock INT, " +
                    "price DOUBLE)");

            stmt.execute("CREATE TABLE IF NOT EXISTS Invoices (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "customer_name VARCHAR(255), " +
                    "invoice_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");

            stmt.execute("CREATE TABLE IF NOT EXISTS InvoiceItems (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "invoice_id INT, " +
                    "product_id INT, " +
                    "quantity INT, " +
                    "price DOUBLE, " +
                    "FOREIGN KEY (invoice_id) REFERENCES Invoices(id), " +
                    "FOREIGN KEY (product_id) REFERENCES Products(id))");
            
            System.out.println("Database tables initialized.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
