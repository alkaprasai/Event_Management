package com.controller;

import com.service.UserActivityService;
import com.service.UserBookingService;
import com.util.SessionUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/continue-payment")
public class ContinuePaymentServlet extends HttpServlet {

    // Service for user activity validation
    private final UserActivityService activityService =
            new UserActivityService();

    // Service for booking/payment logic
    private final UserBookingService bookingService =
            new UserBookingService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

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

        // Get booking id from URL
        String bookingIdParam =
                request.getParameter("booking_id");

        HttpSession session =
                request.getSession();

        int bookingId;

        // Read booking id from URL
        if (bookingIdParam != null &&
                !bookingIdParam.trim().isEmpty()) {

            bookingId =
                    Integer.parseInt(bookingIdParam);

        }
        // Otherwise read from session
        else if (session.getAttribute("bookingId") != null) {

            bookingId =
                    Integer.parseInt(
                            session.getAttribute("bookingId")
                                    .toString()
                    );

        }
        // If no booking id exists
        else {

            response.sendRedirect(
                    request.getContextPath()
                            + "/Activity"
            );
            return;
        }

        // Prevent unauthorized access
        if (!activityService.isUserBooking(
                bookingId,
                userId
        )) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/Activity"
            );
            return;
        }

        // Check if hold booking expired
        if (bookingService.isHoldExpired(
                bookingId
        )) {

            // Expire booking automatically
            bookingService.expireHoldBooking(
                    bookingId
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Activity"
            );
            return;
        }

        // Store booking id in session
        session.setAttribute(
                "bookingId",
                bookingId
        );

        // Redirect to payment page
        response.sendRedirect(
                request.getContextPath()
                        + "/payment"
        );
    }
}