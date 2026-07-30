package com.college.crm.controller;

import com.college.crm.dao.EmployeeDao;
import com.college.crm.model.*;
import com.college.crm.util.ValidationUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/employees")
public class EmployeeServlet extends BaseServlet {

    private final EmployeeDao dao = new EmployeeDao();

    private boolean admin(HttpServletRequest r) {
        Employee user = (Employee) r.getSession().getAttribute("user");
        return user != null && "ADMIN".equals(user.getRole());
    }

    @Override
    protected void doGet(HttpServletRequest r, HttpServletResponse p) throws ServletException, IOException {
        if (!admin(r)) {
            p.sendError(403);
            return;
        }
        try {
            if ("delete".equals(r.getParameter("action"))) {
                dao.delete(id(r));
                flash(r, "success", "Employee deleted.");
                go(p, "employees");
                return;
            }
            r.setAttribute("employees", dao.all());
            r.getRequestDispatcher("/employees.jsp").forward(r, p);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest r, HttpServletResponse p) throws IOException {
        if (!admin(r)) {
            p.sendError(403);
            return;
        }
        try {
            if (ValidationUtil.blank(r.getParameter("name")) || !ValidationUtil.email(r.getParameter("email"))) {
                throw new IllegalArgumentException("Enter valid employee details.");
            }
            Employee e = new Employee();
            e.setName(r.getParameter("name").trim());
            e.setEmail(r.getParameter("email").trim());
            e.setPassword(r.getParameter("password"));
            e.setRole(r.getParameter("role"));
            
            dao.save(e);
            flash(r, "success", "Employee added.");
        } catch (Exception e) {
            flash(r, "danger", e.getMessage());
        }
        go(p, "employees");
    }
}
