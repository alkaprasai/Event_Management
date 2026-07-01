package com.dao;

import com.model.ExpenseModel;
import com.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminExpenseDAO {

    // Fetch all active expense records Jayanta
    public List<ExpenseModel> findAll() {

        List<ExpenseModel> list = new ArrayList<>();

        String sql =
                "SELECT * FROM expense " +
                        "WHERE status='Active' " +
                        "ORDER BY expense_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Convert each database row into ExpenseModel object
            while (rs.next()) {
                list.add(mapExpense(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Fetch single expense by expense id
    public ExpenseModel findById(int id) {

        String sql =
                "SELECT * FROM expense " +
                        "WHERE expense_id=? " +
                        "AND status='Active'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            // Return expense if found
            if (rs.next()) {
                return mapExpense(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Insert new expense into database Jayanta
    public boolean insert(ExpenseModel e) {

        String sql = """
            INSERT INTO expense(
                booking_id,
                expense_category,
                amount,
                expense_date,
                description,
                status
            )
            VALUES (?, ?, ?, ?, ?, 'Active')
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Store booking id if available
            if (e.getBookingId() > 0) {
                ps.setInt(1, e.getBookingId());
            } else {
                ps.setNull(1, Types.INTEGER);
            }

            ps.setString(2, e.getExpenseCategory());
            ps.setDouble(3, e.getAmount());
            ps.setString(4, e.getExpenseDate());
            ps.setString(5, e.getDescription());

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {

            ex.printStackTrace();
            return false;
        }
    }

    // Update existing expense data
    public boolean update(ExpenseModel e) {

        String sql = """
            UPDATE expense
            SET booking_id=?,
                expense_category=?,
                amount=?,
                expense_date=?,
                description=?
            WHERE expense_id=?
            AND status='Active'
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Update booking id if available
            if (e.getBookingId() > 0) {
                ps.setInt(1, e.getBookingId());
            } else {
                ps.setNull(1, Types.INTEGER);
            }

            ps.setString(2, e.getExpenseCategory());
            ps.setDouble(3, e.getAmount());
            ps.setString(4, e.getExpenseDate());
            ps.setString(5, e.getDescription());
            ps.setInt(6, e.getExpenseId());

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {

            ex.printStackTrace();
            return false;
        }
    }

    // Soft delete expense and related payment
    // Marks both records as Inactive instead of removing them
    public boolean delete(int id) {

        String updatePaymentSql =
                "UPDATE payment " +
                        "SET status='Inactive' " +
                        "WHERE expense_id=?";

        String updateExpenseSql =
                "UPDATE expense " +
                        "SET status='Inactive' " +
                        "WHERE expense_id=?";

        try (Connection conn = DBConnection.getConnection()) {

            // Start transaction
            conn.setAutoCommit(false);

            try (PreparedStatement psPayment =
                         conn.prepareStatement(updatePaymentSql);

                 PreparedStatement psExpense =
                         conn.prepareStatement(updateExpenseSql)) {

                // Inactivate related payment records
                psPayment.setInt(1, id);
                psPayment.executeUpdate();

                // Inactivate expense record
                psExpense.setInt(1, id);

                int result = psExpense.executeUpdate();

                // Save transaction changes
                conn.commit();

                return result > 0;

            } catch (Exception e) {

                // Undo changes if error occurs
                conn.rollback();

                e.printStackTrace();
                return false;
            }

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Count total active expenses
    public int count() {

        String sql =
                "SELECT COUNT(*) " +
                        "FROM expense " +
                        "WHERE status='Active'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;

        } catch (Exception e) {

            return 0;
        }
    }

    // Calculate total expense amount from all database records
    // This includes Active and Inactive records
    public double totalAmount() {

        String sql =
                "SELECT COALESCE(SUM(amount), 0) " +
                        "FROM expense";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getDouble(1) : 0;

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // Convert ResultSet row into ExpenseModel object
    private ExpenseModel mapExpense(ResultSet rs)
            throws SQLException {

        ExpenseModel e = new ExpenseModel();

        e.setExpenseId(rs.getInt("expense_id"));
        e.setBookingId(rs.getInt("booking_id"));
        e.setExpenseCategory(rs.getString("expense_category"));
        e.setAmount(rs.getDouble("amount"));
        e.setExpenseDate(rs.getString("expense_date"));
        e.setDescription(rs.getString("description"));

        // Read status safely if column exists
        try {
            e.setStatus(rs.getString("status"));

        } catch (Exception ignored) {
        }

        return e;
    }

    // Search active expenses using keyword
    public List<ExpenseModel> searchExpenses(String keyword) {

        List<ExpenseModel> list = new ArrayList<>();

        String sql = """
        SELECT * FROM expense
        WHERE status='Active'
        AND (
            CAST(expense_id AS CHAR) LIKE ?
            OR CAST(booking_id AS CHAR) LIKE ?
            OR expense_category LIKE ?
            OR CAST(amount AS CHAR) LIKE ?
            OR expense_date LIKE ?
        )
        ORDER BY expense_id DESC
    """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Search keyword with wildcard
            String search =
                    "%" + keyword.trim() + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);
            ps.setString(4, search);
            ps.setString(5, search);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(mapExpense(rs));
                }
            }
 
        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}