package com.dao;

import com.model.UserModel;
import com.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // Register new user into database
    public boolean registerUser(UserModel user) {

        String sql =
                "INSERT INTO users(" +
                        "full_name, email, phone, password, " +
                        "role, gender, profile_pic, address" +
                        ") VALUES(?,?,?,?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());
            ps.setString(4, user.getPassword());
            ps.setString(5, user.getRole());
            ps.setString(6, user.getGender());
            ps.setString(7, user.getProfilePic());
            ps.setString(8, user.getAddress());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Check whether email already exists
    public boolean emailExists(String email) {

        String sql =
                "SELECT user_id " +
                        "FROM users " +
                        "WHERE email=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                // True if matching email found
                return rs.next();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Check whether phone number already exists
    public boolean phoneExists(String phone) {

        String sql =
                "SELECT user_id " +
                        "FROM users " +
                        "WHERE phone=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, phone);

            try (ResultSet rs = ps.executeQuery()) {

                // True if matching phone found
                return rs.next();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Check whether full name already exists
    public boolean nameExists(String fullName) {

        String sql =
                "SELECT user_id " +
                        "FROM users " +
                        "WHERE full_name=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, fullName);

            try (ResultSet rs = ps.executeQuery()) {

                // True if matching name found
                return rs.next();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Fetch user using email address
    public UserModel getUserByEmail(String email) {

        UserModel user = null;

        String sql =
                "SELECT * FROM users " +
                        "WHERE email=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                // Convert database row into UserModel
                if (rs.next()) {
                    user = mapUser(rs);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return user;
    }

    // Fetch user using user id
    public UserModel getUserById(int userId) {

        UserModel user = null;

        String sql =
                "SELECT * FROM users " +
                        "WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                // Convert database row into UserModel
                if (rs.next()) {
                    user = mapUser(rs);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return user;
    }

    // Check whether important profile fields are completed
    public boolean isProfileComplete(int userId) {

        String sql =
                "SELECT full_name, email, phone, address " +
                        "FROM users " +
                        "WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return rs.getString("full_name") != null
                            && !rs.getString("full_name").isBlank()

                            && rs.getString("email") != null
                            && !rs.getString("email").isBlank()

                            && rs.getString("phone") != null
                            && !rs.getString("phone").isBlank()

                            && rs.getString("address") != null
                            && !rs.getString("address").isBlank();
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Update user profile details
    public boolean updateUser(UserModel user) {

        String sql =
                "UPDATE users " +
                        "SET full_name=?, " +
                        "email=?, " +
                        "phone=?, " +
                        "gender=?, " +
                        "address=?, " +
                        "profile_pic=? " +
                        "WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());
            ps.setString(4, user.getGender());
            ps.setString(5, user.getAddress());
            ps.setString(6, user.getProfilePic());
            ps.setInt(7, user.getUserId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Convert ResultSet row into UserModel object
    private UserModel mapUser(ResultSet rs)
            throws Exception {

        UserModel user = new UserModel();

        user.setUserId(rs.getInt("user_id"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setPhone(rs.getString("phone"));
        user.setPassword(rs.getString("password"));
        user.setRole(rs.getString("role"));
        user.setGender(rs.getString("gender"));
        user.setAddress(rs.getString("address"));
        user.setProfilePic(rs.getString("profile_pic"));

        return user;
    }
}