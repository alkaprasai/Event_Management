package com.controller;

import com.service.AdminBookingService;
import com.service.AdminVenueService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/bookings")
public class AdminBookingServlet extends HttpServlet {

    // Service object for booking related business logic
    private final AdminBookingService bookingService = new AdminBookingService();

    // Service object for venue related business logic
    private final AdminVenueService venueService = new AdminVenueService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get booking status filter from URL
        String status = request.getParameter("status");

        // Get search keyword from URL
        String search = request.getParameter("search");

        // Default status if nothing is selected
        if (status == null || status.isBlank()) {
            status = "all";
        }

        // If search text exists → search bookings
        if (search != null && !search.trim().isEmpty()) {

            request.setAttribute(
                    "bookings",
                    bookingService.searchBookings(search, status)
            );

        }
        // If status is "all" → fetch all bookings
        else if ("all".equalsIgnoreCase(status)) {

            request.setAttribute(
                    "bookings",
                    bookingService.findAll()
            );

        }
        // Otherwise → fetch bookings by selected status
        else {

            request.setAttribute(
                    "bookings",
                    bookingService.findByStatus(status)
            );
        }

        // Store active filter status for JSP UI highlighting
        request.setAttribute("activeStatus", status);

        // Load all venues for dropdowns/cards/etc.
        request.setAttribute("venues", venueService.findAll());

        // Total booking count for dashboard/statistics
        request.setAttribute("bookingCount", bookingService.count());

        // Forward request to admin bookings page
        request.getRequestDispatcher("/WEB-INF/jsp_a/bookings.jsp")
                .forward(request, response);
    }
}