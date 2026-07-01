package com.controller;

import com.model.VenueModel;
import com.service.AdminVenueService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/venuedetails")
public class UserVenueDetailsServlet extends HttpServlet {

    private final AdminVenueService venueService = new AdminVenueService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("venue_id");

        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/Venue");
            return;
        }

        int venueId;

        try {
            venueId = Integer.parseInt(idParam);
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/Venue");
            return;
        }

        VenueModel venue = venueService.findById(venueId);

        if (venue == null) {
            response.sendRedirect(request.getContextPath() + "/Venue");
            return;
        }

        request.setAttribute("venue", venue);

        request.getRequestDispatcher("/WEB-INF/views/venuedetails.jsp")
                .forward(request, response);
    }
}