package com.dao;

import com.model.UserModel;
import com.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminUserDAO {

    // Fetch all users from database
    public List<UserModel> findAll() {

        List<UserModel> list = new ArrayList<>();

        String sql =
                "SELECT * FROM users " +
                        "ORDER BY user_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Convert each database row into UserModel object
            while (rs.next()) {

                UserModel user = mapUser(rs);

                list.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Update user role such as user/admin
    public boolean updateRole(int userId,
                              String role) {

        String sql =
                "UPDATE users " +
                        "SET role=? " +
                        "WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, role);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Count total users
    public int count() {

        String sql =
                "SELECT COUNT(*) FROM users";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;

        } catch (Exception e) {

            return 0;
        }
    }

    // Search users by id, name, email, or phone
    public List<UserModel> searchUsers(String keyword) {

        List<UserModel> list = new ArrayList<>();

        String sql = """
        SELECT * FROM users
        WHERE CAST(user_id AS CHAR) LIKE ?
           OR full_name LIKE ?
           OR email LIKE ?
           OR phone LIKE ?
        ORDER BY user_id DESC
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

            try (ResultSet rs = ps.executeQuery()) {

                // Convert each matched row into UserModel object
                while (rs.next()) {

                    UserModel user = mapUser(rs);

                    list.add(user);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Convert ResultSet row into UserModel object
    private UserModel mapUser(ResultSet rs)
            throws SQLException {

        UserModel user = new UserModel();

        user.setUserId(rs.getInt("user_id"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setPhone(rs.getString("phone"));
        user.setGender(rs.getString("gender"));
        user.setAddress(rs.getString("address"));
        user.setProfilePic(rs.getString("profile_pic"));
        user.setRole(rs.getString("role"));

        return user;
    }
}