package com.controller;

import com.model.VenueModel;
import com.service.AdminVenueService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;

@WebServlet("/admin/venues")
@MultipartConfig
public class AdminVenueServlet extends HttpServlet {

    // Service layer for venue operations
    private final AdminVenueService venueService =
            new AdminVenueService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get action from URL
        String action =
                request.getParameter("action");

        // Delete venue
        if ("delete".equals(action)) {

            int id = parseInt(
                    request.getParameter("id")
            );

            venueService.delete(id);

            response.sendRedirect(
                    request.getContextPath()
                            + "/admin/venues"
            );

            return;
        }

        // Get search keyword
        String search =
                request.getParameter("search");

        // Search venues
        if (search != null &&
                !search.trim().isEmpty()) {

            request.setAttribute(
                    "venues",
                    venueService.searchAdminVenues(search)
            );

        }
        // Load all venues
        else {

            request.setAttribute(
                    "venues",
                    venueService.findAll()
            );
        }

        // Venue statistics
        request.setAttribute(
                "venueCount",
                venueService.count()
        );

        // Forward to JSP
        request.getRequestDispatcher(
                "/WEB-INF/jsp_a/venues.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException, ServletException {

        // Create venue object
        VenueModel venue =
                new VenueModel();

        venue.setVenueId(
                parseInt(
                        request.getParameter("venueId")
                )
        );

        venue.setVenueName(
                request.getParameter("venueName")
        );

        venue.setVenueLocation(
                request.getParameter("venueLocation")
        );

        venue.setCapacity(
                parseInt(
                        request.getParameter("capacity")
                )
        );

        venue.setVenueType(
                request.getParameter("venueType")
        );

        venue.setContactNumber(
                request.getParameter("contactNumber")
        );

        venue.setVenueCharge(
                parseDouble(
                        request.getParameter("venueCharge")
                )
        );

        venue.setDescription(
                request.getParameter("description")
        );

        // Clean features before save
        String features =
                request.getParameter("features");

        venue.setFeatures(
                cleanFeatures(features)
        );

        // Handle image upload
        Part imagePart =
                request.getPart("imageFile");

        // Keep old image if no new image
        String oldImage =
                request.getParameter("oldImage");

        String imagePath =
                oldImage;

        // Save new uploaded image
        if (imagePart != null &&
                imagePart.getSize() > 0) {

            String originalFileName =
                    imagePart.getSubmittedFileName();

            String savedFileName =
                    System.currentTimeMillis()
                            + "_"
                            + originalFileName;

            String uploadPath =
                    getServletContext()
                            .getRealPath("/uploads");

            File uploadDir =
                    new File(uploadPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            imagePart.write(
                    uploadPath
                            + File.separator
                            + savedFileName
            );

            imagePath =
                    "uploads/" + savedFileName;
        }

        venue.setVenueImage(imagePath);

        // Save through service layer
        venueService.save(venue);

        // Redirect after form submission
        response.sendRedirect(
                request.getContextPath()
                        + "/admin/venues"
        );
    }

    // Cleans feature text
    private String cleanFeatures(String features) {

        if (features == null) {
            return "";
        }

        String[] lines =
                features.split("\\r?\\n");

        StringBuilder cleaned =
                new StringBuilder();

        for (String line : lines) {

            String item = line.trim();

            if (!item.isEmpty()) {

                cleaned.append(item)
                        .append("\n");
            }
        }

        return cleaned.toString().trim();
    }

    // Safely converts String to int
    private int parseInt(String value) {

        try {

            return Integer.parseInt(value);

        } catch (Exception e) {

            return 0;
        }
    }

    // Safely converts String to double
    private double parseDouble(String value) {

        try {

            return Double.parseDouble(value);

        } catch (Exception e) {

            return 0;
        }
    }
}