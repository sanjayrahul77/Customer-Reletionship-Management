package com.college.crm.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) request;
        HttpServletResponse p = (HttpServletResponse) response;
        
        String uri = r.getRequestURI();
        String context = r.getContextPath();
        
        boolean publicPage = uri.endsWith("login.jsp") || uri.endsWith("/login") 
                || uri.contains("/css/") || uri.contains("/js/");
                
        if (!publicPage && r.getSession(false) == null) {
            p.sendRedirect(context + "/login.jsp");
            return;
        }
        
        chain.doFilter(request, response);
    }
}
