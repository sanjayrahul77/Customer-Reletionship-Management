package com.college.crm.dao;

import com.college.crm.model.Complaint;
import com.college.crm.util.DBConnection;
import java.sql.*;
import java.util.*;

public class ComplaintDao {

    private Complaint map(ResultSet r) throws SQLException {
        Complaint x = new Complaint();
        x.setComplaintId(r.getInt("complaint_id"));
        x.setCustomerId(r.getInt("customer_id"));
        x.setCustomerName(r.getString("customer_name"));
        x.setComplaintDescription(r.getString("complaint_description"));
        x.setStatus(r.getString("status"));
        x.setCreatedDate(r.getTimestamp("created_date").toLocalDateTime());
        return x;
    }

    public List<Complaint> all() throws SQLException {
        List<Complaint> list = new ArrayList<>();
        String q = "SELECT co.*, c.name AS customer_name FROM complaints co " +
                   "JOIN customers c ON c.customer_id = co.customer_id " +
                   "ORDER BY complaint_id DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q);
             ResultSet r = p.executeQuery()) {
            while (r.next()) {
                list.add(map(r));
            }
        }
        return list;
    }

    public void save(Complaint x) throws SQLException {
        boolean add = x.getComplaintId() == 0;
        String q = add ? "INSERT INTO complaints(customer_id, complaint_description, status) VALUES(?,?,?)"
                       : "UPDATE complaints SET customer_id=?, complaint_description=?, status=? WHERE complaint_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, x.getCustomerId());
            p.setString(2, x.getComplaintDescription());
            p.setString(3, x.getStatus());
            if (!add) {
                p.setInt(4, x.getComplaintId());
            }
            p.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String q = "DELETE FROM complaints WHERE complaint_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, id);
            p.executeUpdate();
        }
    }

    public int pending() throws SQLException {
        String q = "SELECT COUNT(*) FROM complaints WHERE status='Pending'";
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
