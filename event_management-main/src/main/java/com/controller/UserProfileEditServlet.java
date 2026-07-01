package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/editProfile")
public class UserProfileEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get existing session without creating a new one
        HttpSession session = request.getSession(false);

        Integer userId = null;

        // Check whether session exists
        if (session != null) {

            // Get logged-in user id from session
            Object userIdObj = session.getAttribute("userId");

            if (userIdObj != null) {
                userId = (Integer) userIdObj;
            }
        }

        // If user is not logged in, redirect to login page
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/Login");
            return;
        }

        // Get profile field user wants to edit
        String field = request.getParameter("field");

        // Allow only valid editable fields
        if (field == null ||
                !(field.equals("fullname")
                        || field.equals("email")
                        || field.equals("phone")
                        || field.equals("gender")
                        || field.equals("address")
                        || field.equals("image"))) {

            // Redirect back if invalid field is requested
            response.sendRedirect(request.getContextPath() + "/Profile");
            return;
        }

        // Send editable field name to JSP page
        request.setAttribute("field", field);

        // Open edit profile page
        request.getRequestDispatcher("/WEB-INF/views/editProfile.jsp")
                .forward(request, response);
    }
}