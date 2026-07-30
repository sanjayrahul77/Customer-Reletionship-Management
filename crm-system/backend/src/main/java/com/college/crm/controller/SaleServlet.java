package com.college.crm.controller;

import com.college.crm.dao.*;
import com.college.crm.util.ValidationUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/sales")
public class SaleServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest r, HttpServletResponse p) throws ServletException, IOException {
        try {
            r.setAttribute("sales", new SaleDao().all());
            r.setAttribute("customers", new CustomerDao().all(""));
            r.setAttribute("products", new ProductDao().all(""));
            r.getRequestDispatcher("/sales.jsp").forward(r, p);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest r, HttpServletResponse p) throws IOException {
        try {
            new SaleDao().create(
                Integer.parseInt(r.getParameter("customerId")),
                Integer.parseInt(r.getParameter("productId")),
                ValidationUtil.positiveInt(r.getParameter("quantity"))
            );
            flash(r, "success", "Sale created and stock updated.");
        } catch (Exception e) {
            flash(r, "danger", e.getMessage());
        }
        go(p, "sales");
    }
}
