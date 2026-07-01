package com.service;

import com.dao.UserBookNowDAO;
//
public class UserBookingService {

    private final UserBookNowDAO bookingDAO = new UserBookNowDAO();

    public double getVenueCharge(int venueId) {
        return bookingDAO.getVenueCharge(venueId);
    }

    public double calculateServiceTotal(String[] serviceIds) {
        return bookingDAO.calculateServiceTotal(serviceIds);
    }

    public double calculateTotal(int venueId, String[] serviceIds) {
        return bookingDAO.calculateTotal(venueId, serviceIds);
    }

    public String getSelectedServiceNames(String[] serviceIds) {
        return bookingDAO.getSelectedServiceNames(serviceIds);
    }

    public boolean isVenueAlreadyBooked(int venueId, String bookingDate) {
        return bookingDAO.isVenueAlreadyBooked(venueId, bookingDate);
    }

    public boolean confirmBookingPayment(int bookingId, String paymentMethod) {
        return bookingDAO.confirmBookingPayment(bookingId, paymentMethod);
    }

    public boolean canCancelFromSuccess(int bookingId, int userId) {
        return bookingDAO.canCancelFromSuccess(bookingId, userId);
    }

    public boolean cancelConfirmedBookingFromSuccess(int bookingId, int userId) {
        return bookingDAO.cancelConfirmedBookingFromSuccess(bookingId, userId);
    }

    public boolean isHoldExpired(int bookingId) {
        return bookingDAO.isHoldExpired(bookingId);
    }

    public boolean expireHoldBooking(int bookingId) {
        return bookingDAO.expireHoldBooking(bookingId);
    }

    public boolean cancelConfirmedBooking(int bookingId, int userId) {
        return bookingDAO.cancelConfirmedBooking(bookingId, userId);
    }

    public boolean cancelPendingBooking(int bookingId, int userId) {
        return bookingDAO.cancelPendingBooking(bookingId, userId);
    }

    public int createFullBookingExpensePayment(
            String themeName,
            String eventType,
            String bookingDate,
            String description,
            int userId,
            int venueId,
            String[] serviceIds
    ) {
        return bookingDAO.createFullBookingExpensePayment(
                themeName,
                eventType,
                bookingDate,
                description,
                userId,
                venueId,
                serviceIds
        );
    }

    public boolean holdBookingPayment(int bookingId) {
        return bookingDAO.holdBookingPayment(bookingId);
    }
}