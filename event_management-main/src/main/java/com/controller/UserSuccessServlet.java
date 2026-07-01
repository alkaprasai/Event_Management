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

@WebServlet("/success")
public class UserSuccessServlet extends HttpServlet {

    private final UserBookingService bookingService = new UserBookingService();

    private void clearBookingSession(HttpSession session) {
        if (session == null) {
            return;
        }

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

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        Integer userId = SessionUtil.getUserId(request);

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/Login");
            return;
        }

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("bookingId") == null) {
            response.sendRedirect(request.getContextPath() + "/Venue");
            return;
        }

        int bookingId = Integer.parseInt(session.getAttribute("bookingId").toString());

        if (bookingService.isHoldExpired(bookingId)) {
            bookingService.expireHoldBooking(bookingId);
            clearBookingSession(session);

            response.sendRedirect(request.getContextPath() + "/Venue");
            return;
        }

        String paymentMethod = request.getParameter("payment_method");

        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            paymentMethod = "Card Payment";
        }

        bookingService.confirmBookingPayment(bookingId, paymentMethod);

        boolean canCancel = bookingService.canCancelFromSuccess(bookingId, userId);

        request.setAttribute("bookingId", bookingId);
        request.setAttribute("canCancel", canCancel);

        clearBookingSession(session);

        request.getRequestDispatcher("/WEB-INF/views/success.jsp")
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.sendRedirect(request.getContextPath() + "/Venue");
    }
}