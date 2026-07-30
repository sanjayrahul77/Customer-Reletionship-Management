package com.college.crm.dao;

import com.college.crm.model.Customer;
import com.college.crm.util.DBConnection;
import java.sql.*;
import java.util.*;

public class CustomerDao {

    private Customer map(ResultSet r) throws SQLException {
        Customer x = new Customer();
        x.setCustomerId(r.getInt("customer_id"));
        x.setName(r.getString("name"));
        x.setEmail(r.getString("email"));
        x.setPhone(r.getString("phone"));
        x.setAddress(r.getString("address"));
        x.setCity(r.getString("city"));
        x.setState(r.getString("state"));
        return x;
    }

    public List<Customer> all(String term) throws SQLException {
        List<Customer> list = new ArrayList<>();
        String q = "SELECT * FROM customers WHERE name LIKE ? OR email LIKE ? OR phone LIKE ? ORDER BY customer_id DESC";
        String t = "%" + (term == null ? "" : term) + "%";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setString(1, t);
            p.setString(2, t);
            p.setString(3, t);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    list.add(map(r));
                }
            }
        }
        return list;
    }

    public Customer find(int id) throws SQLException {
        String q = "SELECT * FROM customers WHERE customer_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, id);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? map(r) : null;
            }
        }
    }

    public void save(Customer x) throws SQLException {
        boolean add = x.getCustomerId() == 0;
        String q = add ? "INSERT INTO customers(name, email, phone, address, city, state) VALUES(?,?,?,?,?,?)"
                       : "UPDATE customers SET name=?, email=?, phone=?, address=?, city=?, state=? WHERE customer_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setString(1, x.getName());
            p.setString(2, x.getEmail());
            p.setString(3, x.getPhone());
            p.setString(4, x.getAddress());
            p.setString(5, x.getCity());
            p.setString(6, x.getState());
            if (!add) {
                p.setInt(7, x.getCustomerId());
            }
            p.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String q = "DELETE FROM customers WHERE customer_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, id);
            p.executeUpdate();
        }
    }

    public int count() throws SQLException {
        return scalar("SELECT COUNT(*) FROM customers");
    }

    public int scalar(String q) throws SQLException {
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
