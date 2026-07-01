package com.service;

import com.dao.AdminBookingDAO;
import com.model.BookingModel;
import java.util.List;

public class AdminBookingService {

    private final AdminBookingDAO bookingDAO = new AdminBookingDAO();

    public List<BookingModel> findAll() {
        return bookingDAO.findAll();
    }

    public BookingModel findById(int id) {
        return bookingDAO.findById(id);
    }

    public boolean save(BookingModel booking) {
        if (booking.getBookingId() > 0) {
            return bookingDAO.update(booking);
        }
        return bookingDAO.insert(booking);
    }

    public List<BookingModel> findByStatus(String status) {
        return bookingDAO.findByStatus(status);
    }

    public List<BookingModel> searchBookings(String keyword, String status) {
        return bookingDAO.searchBookings(keyword, status);
    }

    public int count() {
        return bookingDAO.count();
    }
}