package com.college.crm.controller;

import jakarta.servlet.http.*;
import java.io.IOException;

abstract class BaseServlet extends HttpServlet {

    protected void flash(HttpServletRequest r, String type, String message) {
        r.getSession().setAttribute("flashType", type);
        r.getSession().setAttribute("flash", message);
    }

    protected void go(HttpServletResponse r, String path) throws IOException {
        r.sendRedirect(path);
    }

    protected int id(HttpServletRequest r) {
        return Integer.parseInt(r.getParameter("id"));
    }
}
