package com.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebFilter("/admin/*")
public class AdminAuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        // Convert generic servlet request/response
        // into HTTP specific objects
        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse res =
                (HttpServletResponse) response;

        // Get current requested URL path
        String path = req.getRequestURI();

        // Allow logout request without authentication check
        if (path.endsWith("/admin/logout")) {

            chain.doFilter(request, response);
            return;
        }

        // Get existing session without creating new session
        HttpSession session =
                req.getSession(false);

        // If admin session does not exist,
        // redirect to admin login page
        if (session == null
                || session.getAttribute("admin") == null) {

            res.sendRedirect(
                    req.getContextPath() + "/login-a"
            );

            return;
        }

        // Continue request if admin is authenticated
        chain.doFilter(request, response);
    }
}