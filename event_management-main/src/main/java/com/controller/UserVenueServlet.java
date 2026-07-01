package com.controller;

import com.dao.AdminVenueDAO;
import com.model.VenueModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/Venue")
public class UserVenueServlet extends HttpServlet {

    // DAO for venue related database operations
    private final AdminVenueDAO venueDAO = new AdminVenueDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get search filter values from request
        String location = request.getParameter("location");
        String eventType = request.getParameter("eventType");
        String capacity = request.getParameter("capacity");

        // Check whether any search filter is applied
        boolean hasFilter =
                (location != null && !location.trim().isEmpty()) ||
                        (eventType != null && !eventType.trim().isEmpty()) ||
                        (capacity != null && !capacity.trim().isEmpty());

        List<VenueModel> venues;

        // If filters are applied, search matching venues
        if (hasFilter) {

            venues = venueDAO.searchVenues(
                    location,
                    eventType,
                    capacity
            );

        }
        // Otherwise load all venues
        else {

            venues = venueDAO.findAll();
        }

        // Send venue list to JSP page
        request.setAttribute("venues", venues);

        // Open venue listing page
        request.getRequestDispatcher("/WEB-INF/views/Venue.jsp")
                .forward(request, response);
    }
}