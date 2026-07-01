package com.controller;

import com.service.UserBookingService;
import com.util.SessionUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/cancel-success-booking")
public class CancelSuccessBookingServlet extends HttpServlet {

    // Service for booking business logic
    private final UserBookingService bookingService =
            new UserBookingService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        // Get logged-in user id from session
        Integer userId =
                SessionUtil.getUserId(request);

        // If user is not logged in, redirect to login
        if (userId == null) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/Login"
            );
            return;
        }

        int bookingId;

        // Read booking id safely
        try {

            bookingId =
                    Integer.parseInt(
                            request.getParameter("booking_id")
                    );

        } catch (Exception e) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/Activity"
            );
            return;
        }

        // Cancel booking from success/payment flow
        bookingService.cancelConfirmedBookingFromSuccess(
                bookingId,
                userId
        );

        // Redirect back to activity
        response.sendRedirect(
                request.getContextPath()
                        + "/Activity"
        );
    }
}