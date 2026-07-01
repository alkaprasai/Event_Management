package com.dao;

import com.model.PaymentModel;
import com.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminPaymentDAO {

    // Fetch all active payment records Jayanta
    public List<PaymentModel> findAll() {

        List<PaymentModel> list = new ArrayList<>();

        String sql =
                "SELECT * FROM payment " +
                        "WHERE status='Active' " +
                        "ORDER BY payment_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Convert each database row into PaymentModel object
            while (rs.next()) {
                list.add(mapPayment(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Fetch single active payment by payment id
    public PaymentModel findById(int id) {

        String sql =
                "SELECT * FROM payment " +
                        "WHERE payment_id=? " +
                        "AND status='Active'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                // Return payment if found
                if (rs.next()) {
                    return mapPayment(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Insert new payment into database Jayanta
    public boolean insert(PaymentModel p) {

        String sql = """
            INSERT INTO payment(
                expense_id,
                amount_paid,
                payment_date,
                payment_method,
                payment_status,
                status
            )
            VALUES (?, ?, ?, ?, ?, 'Active')
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Store expense id if available
            if (p.getExpenseId() > 0) {
                ps.setInt(1, p.getExpenseId());
            } else {
                ps.setNull(1, Types.INTEGER);
            }

            ps.setDouble(2, p.getAmountPaid());
            ps.setString(3, p.getPaymentDate());
            ps.setString(4, p.getPaymentMethod());
            ps.setString(5, p.getPaymentStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Update existing active payment
    public boolean update(PaymentModel p) {

        String sql = """
            UPDATE payment
            SET expense_id=?,
                amount_paid=?,
                payment_date=?,
                payment_method=?,
                payment_status=?
            WHERE payment_id=?
            AND status='Active'
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Update expense id if available
            if (p.getExpenseId() > 0) {
                ps.setInt(1, p.getExpenseId());
            } else {
                ps.setNull(1, Types.INTEGER);
            }

            ps.setDouble(2, p.getAmountPaid());
            ps.setString(3, p.getPaymentDate());
            ps.setString(4, p.getPaymentMethod());
            ps.setString(5, p.getPaymentStatus());
            ps.setInt(6, p.getPaymentId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Soft delete payment by marking it as Inactive
    public boolean delete(int id) {

        String sql =
                "UPDATE payment " +
                        "SET status='Inactive' " +
                        "WHERE payment_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Count total active payments
    public int count() {

        String sql =
                "SELECT COUNT(*) " +
                        "FROM payment " +
                        "WHERE status='Active'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;

        } catch (Exception e) {

            return 0;
        }
    }

    // Calculate total paid amount from all database records
    // This includes Active and Inactive records
    public double totalPaid() {

        String sql =
                "SELECT COALESCE(SUM(amount_paid), 0) " +
                        "FROM payment";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getDouble(1) : 0;

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // Convert ResultSet row into PaymentModel object
    private PaymentModel mapPayment(ResultSet rs)
            throws SQLException {

        PaymentModel p = new PaymentModel();

        p.setPaymentId(rs.getInt("payment_id"));
        p.setExpenseId(rs.getInt("expense_id"));
        p.setAmountPaid(rs.getDouble("amount_paid"));
        p.setPaymentDate(rs.getString("payment_date"));
        p.setPaymentMethod(rs.getString("payment_method"));
        p.setPaymentStatus(rs.getString("payment_status"));
        p.setStatus(rs.getString("status"));

        return p;
    }
}