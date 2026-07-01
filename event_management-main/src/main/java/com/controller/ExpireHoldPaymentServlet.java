package com.controller;

import com.service.UserBookingService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/expire-hold-payment")
public class ExpireHoldPaymentServlet extends HttpServlet {

    // Service for booking/payment logic
    private final UserBookingService bookingService =
            new UserBookingService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        // Get existing session
        HttpSession session =
                request.getSession(false);

        // Check whether booking exists in session
        if (session != null &&
                session.getAttribute("bookingId") != null) {

            // Get booking id
            int bookingId =
                    Integer.parseInt(
                            session.getAttribute("bookingId")
                                    .toString()
                    );

            // Expire hold booking
            bookingService.expireHoldBooking(
                    bookingId
            );

            // Remove booking related session data
            session.removeAttribute("bookingId");
            session.removeAttribute("venueId");
            session.removeAttribute("themeName");
            session.removeAttribute("eventType");
            session.removeAttribute("bookingDate");
            session.removeAttribute("description");
            session.removeAttribute("serviceIds");
            session.removeAttribute("selectedServices");
            session.removeAttribute("bookingTotal");
            session.removeAttribute("serviceExpenseTotal");
        }

        // Redirect user back to venue page
        response.sendRedirect(
                request.getContextPath()
                        + "/Venue"
        );
    }
}