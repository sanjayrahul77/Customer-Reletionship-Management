package com.college.crm.dao;

import com.college.crm.model.Product;
import com.college.crm.util.DBConnection;
import java.sql.*;
import java.util.*;

public class ProductDao {

    private Product map(ResultSet r) throws SQLException {
        Product x = new Product();
        x.setProductId(r.getInt("product_id"));
        x.setProductName(r.getString("product_name"));
        x.setCategory(r.getString("category"));
        x.setPrice(r.getDouble("price"));
        x.setStockQuantity(r.getInt("stock_quantity"));
        return x;
    }

    public List<Product> all(String term) throws SQLException {
        List<Product> list = new ArrayList<>();
        String q = "SELECT * FROM products WHERE product_name LIKE ? OR category LIKE ? ORDER BY product_id DESC";
        String t = "%" + (term == null ? "" : term) + "%";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setString(1, t);
            p.setString(2, t);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    list.add(map(r));
                }
            }
        }
        return list;
    }

    public Product find(int id) throws SQLException {
        String q = "SELECT * FROM products WHERE product_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, id);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? map(r) : null;
            }
        }
    }

    public void save(Product x) throws SQLException {
        boolean add = x.getProductId() == 0;
        String q = add ? "INSERT INTO products(product_name, category, price, stock_quantity) VALUES(?,?,?,?)"
                       : "UPDATE products SET product_name=?, category=?, price=?, stock_quantity=? WHERE product_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setString(1, x.getProductName());
            p.setString(2, x.getCategory());
            p.setDouble(3, x.getPrice());
            p.setInt(4, x.getStockQuantity());
            if (!add) {
                p.setInt(5, x.getProductId());
            }
            p.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String q = "DELETE FROM products WHERE product_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, id);
            p.executeUpdate();
        }
    }

    public int count() throws SQLException {
        String q = "SELECT COUNT(*) FROM products";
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
