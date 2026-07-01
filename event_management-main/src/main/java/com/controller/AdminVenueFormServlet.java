package com.controller;

import com.service.AdminVenueService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/venue-form")
public class AdminVenueFormServlet extends HttpServlet {

    // Service layer for venue operations
    private final AdminVenueService venueService =
            new AdminVenueService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get venue id from URL
        String id =
                request.getParameter("id");

        // Load venue data for editing
        if (id != null &&
                !id.trim().isEmpty()) {

            request.setAttribute(
                    "venue",
                    venueService.findById(
                            Integer.parseInt(id)
                    )
            );
        }

        // Forward to venue form page
        request.getRequestDispatcher(
                "/WEB-INF/jsp_a/venue-form.jsp"
        ).forward(request, response);
    }
}