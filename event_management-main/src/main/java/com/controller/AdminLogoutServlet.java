package com.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/admin/logout")
public class AdminLogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // Get current session without creating a new one
        HttpSession session = request.getSession(false);

        // If session exists, destroy it completely
        // This logs out the admin user
        if (session != null) {
            session.invalidate();
        }

        // Redirect admin back to login page
        response.sendRedirect(request.getContextPath() + "/login-a");
    }
}