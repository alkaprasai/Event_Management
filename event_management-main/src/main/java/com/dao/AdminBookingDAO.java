package com.dao;

import com.model.BookingModel;
import com.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminBookingDAO {

    // Fetch all bookings with venue names
    public List<BookingModel> findAll() {

        List<BookingModel> list = new ArrayList<>();

        String sql = """
            SELECT b.*, v.venue_name
            FROM booking b
            LEFT JOIN venue v ON b.venue_id = v.venue_id
            ORDER BY b.booking_id DESC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Convert each database row into BookingModel object
            while (rs.next()) {
                list.add(mapBooking(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Fetch single booking by booking id
    public BookingModel findById(int id) {

        String sql = """
            SELECT b.*, v.venue_name
            FROM booking b
            LEFT JOIN venue v ON b.venue_id = v.venue_id
            WHERE b.booking_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            // Return booking if found
            if (rs.next()) {
                return mapBooking(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Insert new booking into database
    public boolean insert(BookingModel b) {

        String sql = """
            INSERT INTO booking(
                theme_name,
                event_type,
                booking_date,
                booking_status,
                description,
                created_by,
                venue_id
            )
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getThemeName());
            ps.setString(2, b.getEventType());
            ps.setString(3, b.getBookingDate());
            ps.setString(4, b.getBookingStatus());
            ps.setString(5, b.getDescription());

            // Store creator user id if available
            if (b.getCreatedBy() > 0) {
                ps.setInt(6, b.getCreatedBy());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            // Store venue id if available
            if (b.getVenueId() > 0) {
                ps.setInt(7, b.getVenueId());
            } else {
                ps.setNull(7, Types.INTEGER);
            }

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Update existing booking data
    public boolean update(BookingModel b) {

        String sql = """
            UPDATE booking
            SET theme_name=?,
                event_type=?,
                booking_date=?,
                booking_status=?,
                description=?,
                created_by=?,
                venue_id=?
            WHERE booking_id=?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getThemeName());
            ps.setString(2, b.getEventType());
            ps.setString(3, b.getBookingDate());
            ps.setString(4, b.getBookingStatus());
            ps.setString(5, b.getDescription());

            // Update creator user id
            if (b.getCreatedBy() > 0) {
                ps.setInt(6, b.getCreatedBy());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            // Update venue id
            if (b.getVenueId() > 0) {
                ps.setInt(7, b.getVenueId());
            } else {
                ps.setNull(7, Types.INTEGER);
            }

            ps.setInt(8, b.getBookingId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Fetch bookings filtered by booking status
    public List<BookingModel> findByStatus(String status) {

        List<BookingModel> list = new ArrayList<>();

        String sql = """
        SELECT b.*, v.venue_name
        FROM booking b
        LEFT JOIN venue v ON b.venue_id = v.venue_id
        WHERE b.booking_status = ?
        ORDER BY b.booking_id DESC
    """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapBooking(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Count total booking records
    public int count() {

        String sql = "SELECT COUNT(*) FROM booking";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;

        } catch (Exception e) {

            return 0;
        }
    }

    // Convert ResultSet row into BookingModel object
    private BookingModel mapBooking(ResultSet rs)
            throws SQLException {

        BookingModel b = new BookingModel();

        b.setBookingId(rs.getInt("booking_id"));
        b.setThemeName(rs.getString("theme_name"));
        b.setEventType(rs.getString("event_type"));
        b.setBookingDate(rs.getString("booking_date"));
        b.setBookingStatus(rs.getString("booking_status"));
        b.setDescription(rs.getString("description"));

        // Handle nullable created_by column safely
        int createdBy = rs.getInt("created_by");
        b.setCreatedBy(rs.wasNull() ? 0 : createdBy);

        b.setVenueId(rs.getInt("venue_id"));
        b.setVenueName(rs.getString("venue_name"));

        return b;
    }

    // Search bookings using keyword and optional status filter
    public List<BookingModel> searchBookings(String keyword,
                                             String status) {

        List<BookingModel> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
        SELECT b.*, v.venue_name
        FROM booking b
        LEFT JOIN venue v ON b.venue_id = v.venue_id
        WHERE (
            CAST(b.booking_id AS CHAR) LIKE ?
            OR b.theme_name LIKE ?
            OR b.event_type LIKE ?
            OR b.booking_status LIKE ?
            OR v.venue_name LIKE ?
        )
    """);

        // Add status filter only if not "all"
        if (status != null
                && !status.isBlank()
                && !"all".equalsIgnoreCase(status)) {

            sql.append(" AND b.booking_status = ?");
        }

        sql.append(" ORDER BY b.booking_id DESC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql.toString())) {

            // Search keyword with wildcard
            String search = "%" + keyword.trim() + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);
            ps.setString(4, search);
            ps.setString(5, search);

            // Apply status parameter if needed
            if (status != null
                    && !status.isBlank()
                    && !"all".equalsIgnoreCase(status)) {

                ps.setString(6, status);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(mapBooking(rs));
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}