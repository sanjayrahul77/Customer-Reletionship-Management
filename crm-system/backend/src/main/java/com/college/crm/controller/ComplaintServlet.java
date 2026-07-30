package com.college.crm.controller;

import com.college.crm.dao.*;
import com.college.crm.model.Complaint;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/complaints")
public class ComplaintServlet extends BaseServlet {

    private final ComplaintDao dao = new ComplaintDao();

    @Override
    protected void doGet(HttpServletRequest r, HttpServletResponse p) throws ServletException, IOException {
        try {
            if ("delete".equals(r.getParameter("action"))) {
                dao.delete(id(r));
                flash(r, "success", "Complaint deleted.");
                go(p, "complaints");
                return;
            }
            r.setAttribute("complaints", dao.all());
            r.setAttribute("customers", new CustomerDao().all(""));
            r.getRequestDispatcher("/complaints.jsp").forward(r, p);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest r, HttpServletResponse p) throws IOException {
        try {
            Complaint c = new Complaint();
            c.setCustomerId(Integer.parseInt(r.getParameter("customerId")));
            c.setComplaintDescription(r.getParameter("description").trim());
            c.setStatus(r.getParameter("status"));
            dao.save(c);
            flash(r, "success", "Complaint saved.");
        } catch (Exception e) {
            flash(r, "danger", e.getMessage());
        }
        go(p, "complaints");
    }
}
