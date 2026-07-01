package com.controller;

import com.service.UserBookingService;
import com.util.SessionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/hold-payment")
public class UserHoldPaymentServlet extends HttpServlet {

    // Service for booking and payment logic
    private final UserBookingService bookingService =
            new UserBookingService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get logged-in user id
        Integer userId =
                SessionUtil.getUserId(request);

        // Redirect if not logged in
        if (userId == null) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/Login"
            );
            return;
        }

        // Get existing session
        HttpSession session =
                request.getSession(false);

        // Check booking session
        if (session == null ||
                session.getAttribute("bookingId") == null) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/Venue"
            );
            return;
        }

        // Get booking id
        int bookingId =
                Integer.parseInt(
                        session.getAttribute("bookingId")
                                .toString()
                );

        // Check if hold expired
        if (bookingService.isHoldExpired(bookingId)) {

            // Expire booking
            bookingService.expireHoldBooking(bookingId);

            response.sendRedirect(
                    request.getContextPath()
                            + "/Venue"
            );
            return;
        }

        // Mark booking payment as hold/pending
        bookingService.holdBookingPayment(bookingId);

        // Forward to hold page
        request.getRequestDispatcher(
                "/WEB-INF/views/paymentHold.jsp"
        ).forward(request, response);
    }
}