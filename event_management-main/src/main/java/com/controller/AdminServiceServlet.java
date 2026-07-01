package com.controller;

import com.model.ServiceModel;
import com.service.EventServiceService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/services")
public class AdminServiceServlet extends HttpServlet {

    // Service layer for event services
    private final EventServiceService serviceService =
            new EventServiceService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get action from URL
        String action =
                request.getParameter("action");

        // Get search keyword
        String search =
                request.getParameter("search");

        if ("delete".equals(action)) {

            int id = parseInt(request.getParameter("id"));

            if (id > 0) {
                serviceService.deleteService(id);
            }

            response.sendRedirect(request.getContextPath() + "/admin/services");
            return;
        }

        // Load service for editing
        if ("edit".equals(action)) {

            int id = parseInt(
                    request.getParameter("id")
            );

            request.setAttribute(
                    "service",
                    serviceService.findById(id)
            );
        }

        // Search services
        if (search != null &&
                !search.trim().isEmpty()) {

            request.setAttribute(
                    "services",
                    serviceService.searchServices(
                            search.trim()
                    )
            );

        }
        // Load all services
        else {

            request.setAttribute(
                    "services",
                    serviceService.getAllServices()
            );
        }

        // Preserve search text
        request.setAttribute(
                "search",
                search
        );

        // Forward to JSP
        request.getRequestDispatcher(
                "/WEB-INF/jsp_a/services.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        // UTF-8 form support
        request.setCharacterEncoding("UTF-8");

        // Get form values
        int serviceId =
                parseInt(
                        request.getParameter("serviceId")
                );

        String serviceName =
                request.getParameter("serviceName");

        double price =
                parseDouble(
                        request.getParameter("price")
                );

        // Create model object
        ServiceModel service =
                new ServiceModel();

        service.setServiceId(serviceId);
        service.setServiceName(serviceName);
        service.setPrice(price);

        // Save through service layer
        serviceService.save(service);

        // Redirect after submission
        response.sendRedirect(
                request.getContextPath()
                        + "/admin/services"
        );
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