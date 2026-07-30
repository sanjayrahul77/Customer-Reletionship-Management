package com.college.crm.dao;

import com.college.crm.model.Employee;
import com.college.crm.util.DBConnection;
import com.college.crm.util.PasswordUtil;

import java.sql.*;
import java.util.*;

public class EmployeeDao {

    private Employee map(ResultSet r) throws SQLException {
        Employee e = new Employee();
        e.setEmployeeId(r.getInt("employee_id"));
        e.setName(r.getString("name"));
        e.setEmail(r.getString("email"));
        e.setPassword(r.getString("password"));
        e.setRole(r.getString("role"));
        return e;
    }

    public Employee login(String email, String password) throws SQLException {
        String q = "SELECT * FROM employees WHERE email=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setString(1, email);
            try (ResultSet r = p.executeQuery()) {
                if (r.next()) {
                    Employee e = map(r);
                    return PasswordUtil.matches(password, e.getPassword()) ? e : null;
                }
                return null;
            }
        }
    }

    public List<Employee> all() throws SQLException {
        List<Employee> list = new ArrayList<>();
        String q = "SELECT * FROM employees ORDER BY employee_id DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q);
             ResultSet r = p.executeQuery()) {
            while (r.next()) {
                list.add(map(r));
            }
        }
        return list;
    }

    public Employee find(int id) throws SQLException {
        String q = "SELECT * FROM employees WHERE employee_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, id);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? map(r) : null;
            }
        }
    }

    public void save(Employee e) throws SQLException {
        boolean add = e.getEmployeeId() == 0;
        String q = add ? "INSERT INTO employees(name, email, password, role) VALUES(?,?,?,?)"
                       : "UPDATE employees SET name=?, email=?, role=? WHERE employee_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setString(1, e.getName());
            p.setString(2, e.getEmail());
            if (add) {
                p.setString(3, PasswordUtil.hash(e.getPassword()));
                p.setString(4, e.getRole());
            } else {
                p.setString(3, e.getRole());
                p.setInt(4, e.getEmployeeId());
            }
            p.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String q = "DELETE FROM employees WHERE employee_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, id);
            p.executeUpdate();
        }
    }
}
