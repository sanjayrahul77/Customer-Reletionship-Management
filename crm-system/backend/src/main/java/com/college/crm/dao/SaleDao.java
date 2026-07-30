package com.college.crm.dao;

import com.college.crm.model.Sale;
import com.college.crm.util.DBConnection;
import java.sql.*;
import java.util.*;

public class SaleDao {

    private Sale map(ResultSet r) throws SQLException {
        Sale x = new Sale();
        x.setSaleId(r.getInt("sale_id"));
        x.setCustomerName(r.getString("customer_name"));
        x.setProductName(r.getString("product_name"));
        x.setQuantity(r.getInt("quantity"));
        x.setTotalPrice(r.getDouble("total_price"));
        x.setSaleDate(r.getTimestamp("sale_date").toLocalDateTime());
        return x;
    }

    public List<Sale> all() throws SQLException {
        List<Sale> list = new ArrayList<>();
        String q = "SELECT s.*, c.name AS customer_name, p.product_name FROM sales s " +
                   "JOIN customers c ON c.customer_id = s.customer_id " +
                   "JOIN products p ON p.product_id = s.product_id " +
                   "ORDER BY sale_id DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q);
             ResultSet r = p.executeQuery()) {
            while (r.next()) {
                list.add(map(r));
            }
        }
        return list;
    }

    public void create(int customerId, int productId, int quantity) throws SQLException {
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement p = c.prepareStatement("SELECT price, stock_quantity FROM products WHERE product_id=? FOR UPDATE")) {
                p.setInt(1, productId);
                try (ResultSet r = p.executeQuery()) {
                    if (!r.next()) {
                        throw new IllegalArgumentException("Product not found.");
                    }
                    if (r.getInt("stock_quantity") < quantity) {
                        throw new IllegalArgumentException("Insufficient stock.");
                    }
                    double total = r.getDouble("price") * quantity;
                    try (PreparedStatement s = c.prepareStatement("INSERT INTO sales(customer_id, product_id, quantity, total_price) VALUES(?,?,?,?)");
                         PreparedStatement u = c.prepareStatement("UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id=?")) {
                        s.setInt(1, customerId);
                        s.setInt(2, productId);
                        s.setInt(3, quantity);
                        s.setDouble(4, total);
                        s.executeUpdate();

                        u.setInt(1, quantity);
                        u.setInt(2, productId);
                        u.executeUpdate();

                        c.commit();
                    }
                }
            } catch (SQLException | RuntimeException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    public int count() throws SQLException {
        return number("SELECT COUNT(*) FROM sales");
    }

    public double total() throws SQLException {
        String q = "SELECT COALESCE(SUM(total_price), 0) FROM sales";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q);
             ResultSet r = p.executeQuery()) {
            if (r.next()) {
                return r.getDouble(1);
            }
            return 0.0;
        }
    }

    private int number(String q) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q);
             ResultSet r = p.executeQuery()) {
            if (r.next()) {
                return r.getInt(1);
            }
            return 0;
        }
    }
}
