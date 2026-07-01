package com.controller;

import com.model.ServiceModel;
import com.service.EventServiceService;
import com.service.UserAccountService;
import com.service.UserBookingService;
import com.util.SessionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;

@WebServlet("/Booknow")
public class UserBookNowServlet extends HttpServlet {

    private static final ZoneId NEPAL_ZONE = ZoneId.of("Asia/Kathmandu");
    private static final LocalTime BOOKING_CLOSE_TIME = LocalTime.of(14, 0);
    private final UserBookingService bookingService = new UserBookingService();
    private final EventServiceService eventService = new EventServiceService();
    private final UserAccountService userService = new UserAccountService();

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

    private void disableCache(HttpServletResponse response) {
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
    }

    private boolean isPastDate(String bookingDate) {
        try {
            LocalDate selectedDate = LocalDate.parse(bookingDate);
            LocalDate today = LocalDate.now(NEPAL_ZONE);

            return selectedDate.isBefore(today);

        } catch (Exception e) {
            return true;
        }
    }

    private boolean isBookingTimeClosed() {
        LocalTime now = LocalTime.now(NEPAL_ZONE);

        return !now.isBefore(BOOKING_CLOSE_TIME);
    }

    private void reloadBookNowPage(HttpServletRequest request,
                                   HttpServletResponse response,
                                   int venueId,
                                   String themeName,
                                   String eventType,
                                   String bookingDate,
                                   String description,
                                   String[] serviceIds,
                                   String errorMessage)
            throws ServletException, IOException {

        request.setAttribute("errorMessage", errorMessage);

        request.setAttribute("venueId", venueId);
        request.setAttribute("venueCharge", bookingService.getVenueCharge(venueId));
        request.setAttribute("services", eventService.getAllServices());

        request.setAttribute("themeName", themeName);
        request.setAttribute("eventType", eventType);
        request.setAttribute("bookingDate", bookingDate);
        request.setAttribute("description", description);
        request.setAttribute("selectedServiceIds", serviceIds);

        request.getRequestDispatcher("/WEB-INF/views/Booknow.jsp")
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        disableCache(response);

        Integer userId = SessionUtil.getUserId(request);

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/Login");
            return;
        }

        if (!userService.isProfileComplete(userId)) {
            response.sendRedirect(request.getContextPath() + "/Profile");
            return;
        }

        clearBookingSession(request.getSession(false));

        int venueId = 1;
        String venueIdParam = request.getParameter("venue_id");

        if (venueIdParam != null && !venueIdParam.trim().isEmpty()) {
            venueId = Integer.parseInt(venueIdParam);
        }

        double venueCharge = bookingService.getVenueCharge(venueId);
        List<ServiceModel> services = eventService.getAllServices();

        request.setAttribute("venueId", venueId);
        request.setAttribute("venueCharge", venueCharge);
        request.setAttribute("services", services);
        request.setAttribute("todayDate", LocalDate.now(NEPAL_ZONE).toString());

        request.getRequestDispatcher("/WEB-INF/views/Booknow.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        disableCache(response);
        request.setCharacterEncoding("UTF-8");

        Integer userId = SessionUtil.getUserId(request);

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/Login");
            return;
        }

        if (!userService.isProfileComplete(userId)) {
            response.sendRedirect(request.getContextPath() + "/Profile");
            return;
        }

        HttpSession session = request.getSession();
        clearBookingSession(session);

        int venueId = 1;
        String venueIdParam = request.getParameter("venue_id");

        if (venueIdParam != null && !venueIdParam.trim().isEmpty()) {
            venueId = Integer.parseInt(venueIdParam);
        }

        String themeName = request.getParameter("theme_name");
        String eventType = request.getParameter("event_type");
        String bookingDate = request.getParameter("booking_date");
        String description = request.getParameter("description");
        String[] serviceIds = request.getParameterValues("serviceIds");

        LocalDate today =
                LocalDate.now(NEPAL_ZONE);

        LocalDate selectedDate =
                LocalDate.parse(bookingDate);

        if (selectedDate.isEqual(today)
                && isBookingTimeClosed()) {

            reloadBookNowPage(
                    request,
                    response,
                    venueId,
                    themeName,
                    eventType,
                    "",
                    description,
                    serviceIds,
                    "Same-day booking is only allowed before 2 PM."
            );

            return;
        }

        if (bookingDate == null || bookingDate.trim().isEmpty()) {
            reloadBookNowPage(
                    request,
                    response,
                    venueId,
                    themeName,
                    eventType,
                    bookingDate,
                    description,
                    serviceIds,
                    "Please select a booking date."
            );
            return;
        }

        if (isPastDate(bookingDate)) {
            reloadBookNowPage(
                    request,
                    response,
                    venueId,
                    themeName,
                    eventType,
                    "",
                    description,
                    serviceIds,
                    "Past dates are not valid. Please select today or a future date."
            );
            return;
        }

        if (bookingService.isVenueAlreadyBooked(venueId, bookingDate)) {
            reloadBookNowPage(
                    request,
                    response,
                    venueId,
                    themeName,
                    eventType,
                    "",
                    description,
                    serviceIds,
                    "This venue is already booked or on hold for the selected date. Please choose another date."
            );
            return;
        }

        double totalAmount = bookingService.calculateTotal(venueId, serviceIds);
        double serviceExpenseTotal = bookingService.calculateServiceTotal(serviceIds);
        String selectedServices = bookingService.getSelectedServiceNames(serviceIds);

        int bookingId = bookingService.createFullBookingExpensePayment(
                themeName,
                eventType,
                bookingDate,
                description,
                userId,
                venueId,
                serviceIds
        );

        if (bookingId <= 0) {
            reloadBookNowPage(
                    request,
                    response,
                    venueId,
                    themeName,
                    eventType,
                    bookingDate,
                    description,
                    serviceIds,
                    "Booking could not be saved."
            );
            return;
        }

        session.setAttribute("bookingId", bookingId);
        session.setAttribute("venueId", venueId);
        session.setAttribute("themeName", themeName);
        session.setAttribute("eventType", eventType);
        session.setAttribute("bookingDate", bookingDate);
        session.setAttribute("description", description);
        session.setAttribute("serviceIds", serviceIds);
        session.setAttribute("selectedServices", selectedServices);
        session.setAttribute("bookingTotal", totalAmount);
        session.setAttribute("serviceExpenseTotal", serviceExpenseTotal);

        response.sendRedirect(request.getContextPath() + "/payment");
    }
}