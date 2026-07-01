package com.service;

import com.model.UserModel;
import com.util.DBConnection;
import com.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
//
public class AdminAccountService {

    public boolean changePassword(int userId, String newPassword) {
        String sql = "UPDATE users SET password=? WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, PasswordUtil.hashPassword(newPassword));
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateProfile(UserModel admin) {
        String sql = """
                UPDATE users
                SET full_name = ?, email = ?, phone = ?, address = ?, profile_pic = ?
                WHERE user_id = ?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, admin.getFullName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPhone());
            ps.setString(4, admin.getAddress());
            ps.setString(5, admin.getProfilePic());
            ps.setInt(6, admin.getUserId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}