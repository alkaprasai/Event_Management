package com.controller;

import com.model.VenueModel;
import com.service.AdminVenueService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/index")
public class UserIndexServlet extends HttpServlet {

    // Service for venue related operations
    private final AdminVenueService venueService =
            new AdminVenueService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Load featured venues
        List<VenueModel> featuredVenues =
                venueService.findFeatured(4);

        // Send featured venues to JSP
        request.setAttribute(
                "featuredVenues",
                featuredVenues
        );

        // Forward to homepage
        request.getRequestDispatcher(
                "/index.jsp"
        ).forward(request, response);
    }
}