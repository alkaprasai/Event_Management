package com.controller;

import com.model.UserModel;
import com.service.UserAccountService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login-a")
public class LoginAServlet extends HttpServlet {

    // Service for user/admin account logic
    private final UserAccountService userService = new UserAccountService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // Open admin login page
        request.getRequestDispatcher("/WEB-INF/jsp_a/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // Get login form values
        String email = request.getParameter("email");

        String password = request.getParameter("password");

        // Authenticate admin using service layer
        UserModel user = userService.authenticateAdmin(email, password);

        // If admin login is successful
        if (user != null) {

            // Create session and store admin details
            HttpSession session = request.getSession();

            session.setAttribute("admin", user);
            session.setAttribute("adminEmail", user.getEmail());
            session.setAttribute("adminName", user.getFullName());

            // Store admin email in cookie
            Cookie cookie = new Cookie("adminEmail", user.getEmail());

            cookie.setMaxAge(60 * 60);
            cookie.setPath(request.getContextPath());

            response.addCookie(cookie);

            // Redirect to admin dashboard
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }

        // Show error message
        request.setAttribute("error", "Incorrect email or password");

        // Keep entered email
        request.setAttribute("email", email);

        request.getRequestDispatcher("/WEB-INF/jsp_a/login.jsp").forward(request, response);
    }
}