package com.controller;

import com.service.AdminUserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/users")
public class AdminUserServlet extends HttpServlet {

    // Service layer for user operations
    private final AdminUserService userService =
            new AdminUserService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get search keyword
        String search =
                request.getParameter("search");

        // Search users
        if (search != null &&
                !search.trim().isEmpty()) {

            request.setAttribute(
                    "users",
                    userService.searchUsers(search)
            );

        }
        // Load all users
        else {

            request.setAttribute(
                    "users",
                    userService.findAll()
            );
        }

        // User statistics
        request.setAttribute(
                "userCount",
                userService.count()
        );

        // Forward to JSP
        request.getRequestDispatcher(
                "/WEB-INF/jsp_a/users.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        // Get form values
        int userId =
                parseInt(
                        request.getParameter("userId")
                );

        String role =
                request.getParameter("role");

        // Update user role
        userService.updateRole(userId, role);

        // Redirect after update
        response.sendRedirect(
                request.getContextPath()
                        + "/admin/users"
        );
    }

    // Safely converts String to int
    private int parseInt(String value) {

        try {

            return Integer.parseInt(value);

        } catch (Exception e) {

            return 0;
        }
    }
}