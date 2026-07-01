package com.controller;

import com.service.UserBookingService;
import com.util.SessionUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/cancel-pending-booking")
public class CancelPendingBookingServlet extends HttpServlet {

    private final UserBookingService bookingService = new UserBookingService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Integer userId = SessionUtil.getUserId(request);

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/Login");
            return;
        }

        int bookingId;

        try {
            bookingId = Integer.parseInt(request.getParameter("booking_id"));
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/Activity");
            return;
        }

        boolean cancelled = bookingService.cancelPendingBooking(bookingId, userId);

        response.sendRedirect(request.getContextPath() + "/Activity");
    }
}