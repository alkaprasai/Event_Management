package com.controller;

import com.model.UserModel;
import com.service.AdminAccountService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/admin/change-password")
public class AdminChangePasswordServlet extends HttpServlet {

    // Service object for admin account operations
    private final AdminAccountService adminService =
            new AdminAccountService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Get current session without creating a new one
        HttpSession session = request.getSession(false);

        // If admin is not logged in, redirect to login page
        if (session == null ||
                session.getAttribute("admin") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login-a"
            );
            return;
        }

        // Get logged-in admin from session
        UserModel admin =
                (UserModel) session.getAttribute("admin");

        // Get password values from form
        String newPassword =
                request.getParameter("newPassword");

        String confirmPassword =
                request.getParameter("confirmPassword");

        // Validate empty fields
        if (newPassword == null ||
                confirmPassword == null ||
                newPassword.isBlank() ||
                confirmPassword.isBlank()) {

            request.setAttribute(
                    "error",
                    "Password fields cannot be empty."
            );

            request.setAttribute(
                    "adminProfile",
                    admin
            );

            request.getRequestDispatcher(
                    "/WEB-INF/jsp_a/profile.jsp"
            ).forward(request, response);

            return;
        }

        // Validate password match
        if (!newPassword.equals(confirmPassword)) {

            request.setAttribute(
                    "error",
                    "New password and confirm password do not match."
            );

            request.setAttribute(
                    "adminProfile",
                    admin
            );

            request.getRequestDispatcher(
                    "/WEB-INF/jsp_a/profile.jsp"
            ).forward(request, response);

            return;
        }

        // Update password using service layer
        boolean updated =
                adminService.changePassword(
                        admin.getUserId(),
                        newPassword
                );

        // Success message
        if (updated) {

            request.setAttribute(
                    "success",
                    "Password changed successfully."
            );

        } else {

            request.setAttribute(
                    "error",
                    "Password change failed."
            );
        }

        // Send profile back to JSP
        request.setAttribute(
                "adminProfile",
                admin
        );

        request.getRequestDispatcher(
                "/WEB-INF/jsp_a/profile.jsp"
        ).forward(request, response);
    }
}