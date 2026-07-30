package com.college.crm.controller;

import com.college.crm.dao.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/reports")
public class ReportServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest r, HttpServletResponse p) throws ServletException, IOException {
        try {
            CustomerDao c = new CustomerDao();
            SaleDao s = new SaleDao();
            r.setAttribute("customers", c.count());
            r.setAttribute("sales", s.count());
            r.setAttribute("revenue", s.total());
            r.setAttribute("pending", new ComplaintDao().pending());
            
            r.getRequestDispatcher("/reports.jsp").forward(r, p);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
