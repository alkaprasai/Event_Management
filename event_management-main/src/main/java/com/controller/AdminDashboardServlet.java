package com.controller;

import com.service.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    // Service objects for business logic
    private final AdminUserService userService =
            new AdminUserService();

    private final AdminVenueService venueService =
            new AdminVenueService();

    private final AdminBookingService bookingService =
            new AdminBookingService();

    private final AdminExpenseService expenseService =
            new AdminExpenseService();

    private final AdminPaymentService paymentService =
            new AdminPaymentService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Calculate total amount received from payments
        double totalPaid =
                paymentService.totalPaid();

        // Calculate total expenses
        double totalExpenses =
                expenseService.totalAmount();

        // Revenue = Total Income - Total Expense
        double revenueTrend =
                totalPaid - totalExpenses;

        // Dashboard statistics counts
        request.setAttribute(
                "userCount",
                userService.count()
        );

        request.setAttribute(
                "venueCount",
                venueService.count()
        );

        request.setAttribute(
                "bookingCount",
                bookingService.count()
        );

        request.setAttribute(
                "expenseCount",
                expenseService.count()
        );

        request.setAttribute(
                "paymentCount",
                paymentService.count()
        );

        // Fetch recent bookings
        request.setAttribute(
                "recentBookings",
                bookingService.findAll()
        );

        // Fetch recent payments
        request.setAttribute(
                "recentPayments",
                paymentService.findAll()
        );

        // Financial summary
        request.setAttribute(
                "totalPaid",
                totalPaid
        );

        request.setAttribute(
                "totalExpenses",
                totalExpenses
        );

        request.setAttribute(
                "revenueTrend",
                revenueTrend
        );

        // Forward to dashboard JSP
        request.getRequestDispatcher(
                "/WEB-INF/jsp_a/index.jsp"
        ).forward(request, response);
    }
}