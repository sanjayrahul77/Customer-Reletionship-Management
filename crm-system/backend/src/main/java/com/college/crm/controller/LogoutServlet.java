package com.college.crm.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest r, HttpServletResponse p) throws IOException {
        r.getSession().invalidate();
        p.sendRedirect(r.getContextPath() + "/login.jsp");
    }
}
