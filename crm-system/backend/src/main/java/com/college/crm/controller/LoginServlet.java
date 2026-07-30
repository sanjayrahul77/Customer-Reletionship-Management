package com.college.crm.controller;

import com.college.crm.dao.EmployeeDao;
import com.college.crm.model.Employee;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends BaseServlet {

    @Override
    protected void doPost(HttpServletRequest r, HttpServletResponse p) throws IOException {
        try {
            Employee e = new EmployeeDao().login(r.getParameter("email"), r.getParameter("password"));
            if (e == null) {
                flash(r, "danger", "Invalid email or password.");
                go(p, "login.jsp");
                return;
            }
            HttpSession s = r.getSession();
            s.setAttribute("user", e);
            s.setMaxInactiveInterval(30 * 60);
            go(p, "dashboard");
        } catch (Exception e) {
            flash(r, "danger", "Unable to sign in.");
            go(p, "login.jsp");
        }
    }
}
