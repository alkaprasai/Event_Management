package com.dao;

import com.model.ActivityModel;
import com.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserActivityDAO {

    // Fetch all booking/activity details of a specific user
    public List<ActivityModel> getUserActivities(int userId) {

        List<ActivityModel> list = new ArrayList<>();

        String sql = """
            SELECT 
                b.booking_id,
                b.theme_name,
                b.event_type,
                b.booking_date,
                b.booking_status,
                b.description AS booking_description,
                
                CASE
                    WHEN b.booking_status = 'Confirmed'
                    AND b.booking_date >= CURDATE()
                   THEN 1
                   ELSE 0
                END AS can_cancel,
                
                v.venue_id,
                v.venue_name,
                v.venue_location,
                v.venue_image,

                e.expense_id,
                e.expense_category,
                e.amount,

                p.payment_id,
                p.amount_paid,
                p.payment_date,
                p.payment_method,
                p.payment_status

            FROM booking b
            LEFT JOIN venue v ON b.venue_id = v.venue_id
            LEFT JOIN expense e ON b.booking_id = e.booking_id
            LEFT JOIN payment p ON e.expense_id = p.expense_id
            WHERE b.created_by = ?
            ORDER BY b.booking_id DESC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Set current logged-in user id
            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                // Convert each database row into ActivityModel object
                while (rs.next()) {

                    ActivityModel activity = new ActivityModel();

                    // Booking details
                    activity.setBookingId(rs.getInt("booking_id"));
                    activity.setThemeName(rs.getString("theme_name"));
                    activity.setEventType(rs.getString("event_type"));
                    activity.setBookingDate(rs.getString("booking_date"));
                    activity.setBookingStatus(rs.getString("booking_status"));
                    activity.setBookingDescription(rs.getString("booking_description"));

                    // Venue details
                    activity.setVenueId(rs.getInt("venue_id"));
                    activity.setVenueName(rs.getString("venue_name"));
                    activity.setVenueLocation(rs.getString("venue_location"));
                    activity.setVenueImage(rs.getString("venue_image"));

                    // Expense details
                    activity.setExpenseId(rs.getInt("expense_id"));
                    activity.setExpenseCategory(rs.getString("expense_category"));
                    activity.setExpenseAmount(rs.getDouble("amount"));

                    // Payment details
                    activity.setPaymentId(rs.getInt("payment_id"));
                    activity.setAmountPaid(rs.getDouble("amount_paid"));
                    activity.setPaymentDate(rs.getString("payment_date"));
                    activity.setPaymentMethod(rs.getString("payment_method"));
                    activity.setPaymentStatus(rs.getString("payment_status"));

                    // True only if confirmed booking date is still upcoming
                    activity.setCanCancel(rs.getInt("can_cancel") == 1);

                    list.add(activity);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Check whether a booking belongs to the logged-in user
    public boolean isUserBooking(int bookingId,
                                 int userId) {

        String sql =
                "SELECT booking_id FROM booking " +
                        "WHERE booking_id = ? AND created_by = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {

                // If record exists, booking belongs to this user
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}