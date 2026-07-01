package com.controller;

import com.model.UserModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/admin/profile")
public class AdminProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get existing session
        HttpSession session =
                request.getSession(false);

        // If admin is not logged in, redirect to login
        if (session == null ||
                session.getAttribute("admin") == null) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/login-a"
            );

            return;
        }

        // Get logged-in admin from session
        UserModel admin =
                (UserModel) session.getAttribute("admin");

        // Send admin data to JSP
        request.setAttribute(
                "adminProfile",
                admin
        );

        // Forward to profile page
        request.getRequestDispatcher(
                "/WEB-INF/jsp_a/profile.jsp"
        ).forward(request, response);
    }
}