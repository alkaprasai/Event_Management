package com.dao;

import com.util.DBConnection;
import java.sql.*;

public class UserBookNowDAO {

    public double getVenueCharge(int venueId) {
        String sql = "SELECT venue_charge FROM venue WHERE venue_id=? AND status='Active'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, venueId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("venue_charge");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public double calculateServiceTotal(String[] serviceIds) {
        double total = 0;

        if (serviceIds == null) {
            return total;
        }

        String sql = "SELECT price FROM service WHERE service_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            for (String id : serviceIds) {
                if (id == null || id.trim().isEmpty()) {
                    continue;
                }

                ps.setInt(1, Integer.parseInt(id));

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        total += rs.getDouble("price");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    public double calculateTotal(int venueId, String[] serviceIds) {
        return getVenueCharge(venueId) + calculateServiceTotal(serviceIds);
    }

    public String getSelectedServiceNames(String[] serviceIds) {
        if (serviceIds == null || serviceIds.length == 0) {
            return "No extra service selected";
        }

        StringBuilder names = new StringBuilder();
        String sql = "SELECT service_name FROM service WHERE service_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            for (String id : serviceIds) {
                if (id == null || id.trim().isEmpty()) {
                    continue;
                }

                ps.setInt(1, Integer.parseInt(id));

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        if (names.length() > 0) {
                            names.append(", ");
                        }

                        names.append(rs.getString("service_name"));
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return names.length() == 0 ? "No extra service selected" : names.toString();
    }

    public int createFullBookingExpensePayment(String themeName,
                                               String eventType,
                                               String bookingDate,
                                               String description,
                                               int userId,
                                               int venueId,
                                               String[] serviceIds) {

        int bookingId = 0;
        int expenseId = 0;

        String selectedServices = getSelectedServiceNames(serviceIds);
        double totalAmount = calculateTotal(venueId, serviceIds);
        double finalPaidAmount = totalAmount + (totalAmount * 0.10);

        String bookingSql =
                "INSERT INTO booking(theme_name,event_type,booking_date,booking_status,description,created_by,venue_id,hold_payment) " +
                        "VALUES(?,?,?,?,?,?,?,DATE_ADD(NOW(),INTERVAL 1 HOUR))";

        String expenseSql =
                "INSERT INTO expense(booking_id,expense_category,amount,expense_date,description,status) " +
                        "VALUES(?,?,?,?,?,?)";

        String paymentSql =
                "INSERT INTO payment(expense_id,amount_paid,payment_date,payment_method,payment_status,status) " +
                        "VALUES(?,?,CURDATE(),?,?,?)";

        String bookingServiceSql =
                "INSERT INTO booking_service(booking_id,service_id) VALUES(?,?)";

        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(bookingSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, themeName);
                ps.setString(2, eventType);
                ps.setString(3, bookingDate);
                ps.setString(4, "Pending");
                ps.setString(5, description);
                ps.setInt(6, userId);
                ps.setInt(7, venueId);
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        bookingId = rs.getInt(1);
                    }
                }
            }

            if (bookingId <= 0) {
                throw new SQLException("Booking insert failed.");
            }

            try (PreparedStatement ps = conn.prepareStatement(expenseSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, bookingId);
                ps.setString(2, selectedServices);
                ps.setDouble(3, totalAmount);
                ps.setString(4, bookingDate);

                // This now stores the user-added description in admin expense info button.
                ps.setString(5, description);

                ps.setString(6, "Active");
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        expenseId = rs.getInt(1);
                    }
                }
            }

            if (expenseId <= 0) {
                throw new SQLException("Expense insert failed.");
            }

            try (PreparedStatement ps = conn.prepareStatement(paymentSql)) {
                ps.setInt(1, expenseId);
                ps.setDouble(2, finalPaidAmount);
                ps.setString(3, "Not Selected");
                ps.setString(4, "Pending");
                ps.setString(5, "Active");
                ps.executeUpdate();
            }

            if (serviceIds != null) {
                try (PreparedStatement ps = conn.prepareStatement(bookingServiceSql)) {
                    for (String id : serviceIds) {
                        if (id == null || id.trim().isEmpty()) {
                            continue;
                        }

                        ps.setInt(1, bookingId);
                        ps.setInt(2, Integer.parseInt(id));
                        ps.addBatch();
                    }

                    ps.executeBatch();
                }
            }

            conn.commit();
            return bookingId;

        } catch (Exception e) {
            e.printStackTrace();

            if (conn != null) {
                try {
                    conn.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

            return 0;

        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public boolean confirmBookingPayment(int bookingId, String paymentMethod) {
        String sql =
                "UPDATE booking b " +
                        "JOIN expense e ON b.booking_id=e.booking_id " +
                        "JOIN payment p ON e.expense_id=p.expense_id " +
                        "SET b.booking_status='Confirmed', " +
                        "b.hold_payment=NULL, " +
                        "p.payment_status='Paid', " +
                        "p.payment_method=?, " +
                        "p.payment_date=CURDATE(), " +
                        "p.status='Active', " +
                        "e.status='Active' " +
                        "WHERE b.booking_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, paymentMethod);
            ps.setInt(2, bookingId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean holdBookingPayment(int bookingId) {
        String sql =
                "UPDATE booking b " +
                        "JOIN expense e ON b.booking_id=e.booking_id " +
                        "JOIN payment p ON e.expense_id=p.expense_id " +
                        "SET b.booking_status='Pending', " +
                        "b.hold_payment=DATE_ADD(NOW(),INTERVAL 1 HOUR), " +
                        "p.payment_status='Pending', " +
                        "p.payment_method='On Hold', " +
                        "p.payment_date=CURDATE(), " +
                        "p.status='Active', " +
                        "e.status='Active' " +
                        "WHERE b.booking_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isHoldExpired(int bookingId) {
        String sql = "SELECT hold_payment FROM booking WHERE booking_id=? AND booking_status='Pending'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Timestamp holdPayment = rs.getTimestamp("hold_payment");
                    return holdPayment != null &&
                            holdPayment.before(new Timestamp(System.currentTimeMillis()));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean expireHoldBooking(int bookingId) {
        String sql =
                "UPDATE booking b " +
                        "JOIN expense e ON b.booking_id=e.booking_id " +
                        "JOIN payment p ON e.expense_id=p.expense_id " +
                        "SET b.booking_status='Cancelled', " +
                        "e.status='Inactive', " +
                        "p.status='Inactive', " +
                        "p.payment_status='Pending' " +
                        "WHERE b.booking_id=? AND b.booking_status='Pending'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isVenueAlreadyBooked(int venueId, String bookingDate) {
        String sql =
                "SELECT COUNT(*) FROM booking " +
                        "WHERE venue_id=? AND booking_date=? " +
                        "AND booking_status IN('Pending','Confirmed')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, venueId);
            ps.setString(2, bookingDate);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean canCancelFromSuccess(int bookingId, int userId) {
        String sql =
                "SELECT COUNT(*) FROM booking " +
                        "WHERE booking_id=? AND created_by=? AND booking_status='Confirmed'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean cancelPendingBooking(int bookingId, int userId) {
        String sql =
                "UPDATE booking b " +
                        "JOIN expense e ON b.booking_id=e.booking_id " +
                        "JOIN payment p ON e.expense_id=p.expense_id " +
                        "SET b.booking_status='Cancelled', " +
                        "e.status='Inactive', " +
                        "p.status='Inactive' " +
                        "WHERE b.booking_id=? AND b.created_by=? AND b.booking_status='Pending'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean cancelConfirmedBooking(int bookingId, int userId) {
        String sql =
                "UPDATE booking b " +
                        "JOIN expense e ON b.booking_id=e.booking_id " +
                        "JOIN payment p ON e.expense_id=p.expense_id " +
                        "SET b.booking_status='Cancelled', " +
                        "e.status='Inactive', " +
                        "p.status='Inactive' " +
                        "WHERE b.booking_id=? AND b.created_by=? AND b.booking_status='Confirmed'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean cancelConfirmedBookingFromSuccess(int bookingId, int userId) {
        return cancelConfirmedBooking(bookingId, userId);
    }
}