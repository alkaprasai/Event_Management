package com.controller;

import com.util.SessionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/payment")
public class UserPaymentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get logged-in user id from session
        Integer userId = SessionUtil.getUserId(request);

        // If user is not logged in, redirect to login page
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/Login");
            return;
        }

        // Get existing session without creating a new one
        HttpSession session = request.getSession(false);

        // If booking session data does not exist,
        // redirect user back to venue page
        if (session == null || session.getAttribute("bookingId") == null) {

            response.sendRedirect(request.getContextPath() + "/Venue");
            return;
        }

        // Open payment page
        request.getRequestDispatcher("/WEB-INF/views/payment.jsp")
                .forward(request, response);
    }
}