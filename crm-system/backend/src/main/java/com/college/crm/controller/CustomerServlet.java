package com.college.crm.controller;

import com.college.crm.dao.CustomerDao;
import com.college.crm.model.Customer;
import com.college.crm.util.ValidationUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/customers")
public class CustomerServlet extends BaseServlet {

    private final CustomerDao dao = new CustomerDao();

    @Override
    protected void doGet(HttpServletRequest r, HttpServletResponse p) throws ServletException, IOException {
        try {
            String a = r.getParameter("action");
            if ("delete".equals(a)) {
                dao.delete(id(r));
                flash(r, "success", "Customer deleted.");
                go(p, "customers");
                return;
            }
            r.setAttribute("customers", dao.all(r.getParameter("search")));
            if ("edit".equals(a)) {
                r.setAttribute("editCustomer", dao.find(id(r)));
            }
            r.getRequestDispatcher("/customers.jsp").forward(r, p);
        } catch (Exception e) {
            flash(r, "danger", "Customer cannot be deleted because related records may exist.");
            go(p, "customers");
        }
    }

    @Override
    protected void doPost(HttpServletRequest r, HttpServletResponse p) throws IOException {
        try {
            if (ValidationUtil.blank(r.getParameter("name")) || !ValidationUtil.email(r.getParameter("email"))) {
                throw new IllegalArgumentException("Enter a name and valid email.");
            }
            Customer c = new Customer();
            if (!ValidationUtil.blank(r.getParameter("id"))) {
                c.setCustomerId(Integer.parseInt(r.getParameter("id")));
            }
            c.setName(r.getParameter("name").trim());
            c.setEmail(r.getParameter("email").trim());
            c.setPhone(r.getParameter("phone").trim());
            c.setAddress(r.getParameter("address").trim());
            c.setCity(r.getParameter("city").trim());
            c.setState(r.getParameter("state").trim());
            
            dao.save(c);
            flash(r, "success", "Customer saved successfully.");
        } catch (Exception e) {
            flash(r, "danger", e.getMessage());
        }
        go(p, "customers");
    }
}
