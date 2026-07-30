package com.college.crm.controller;

import com.college.crm.dao.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest r, HttpServletResponse p) throws ServletException, IOException {
        try {
            CustomerDao c = new CustomerDao();
            r.setAttribute("customerCount", c.count());
            r.setAttribute("productCount", new ProductDao().count());
            
            SaleDao s = new SaleDao();
            r.setAttribute("saleCount", s.count());
            r.setAttribute("salesTotal", s.total());
            r.setAttribute("pendingCount", new ComplaintDao().pending());
            r.setAttribute("recentCustomers", c.all("").stream().limit(5).toList());
            
            r.getRequestDispatcher("/dashboard.jsp").forward(r, p);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
