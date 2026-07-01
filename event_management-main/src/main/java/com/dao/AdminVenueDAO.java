package com.dao;

import com.model.VenueModel;
import com.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminVenueDAO {

    // Fetch all active venues Alka
    public List<VenueModel> findAll() {

        List<VenueModel> list = new ArrayList<>();

        String sql =
                "SELECT * FROM venue " +
                        "WHERE status='Active' " +
                        "ORDER BY venue_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Convert each database row into VenueModel object
            while (rs.next()) {
                list.add(mapVenue(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Fetch single venue by venue id Alka
    public VenueModel findById(int id) {

        String sql =
                "SELECT * FROM venue " +
                        "WHERE venue_id=? " +
                        "AND status='Active'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                // Return venue if found
                if (rs.next()) {
                    return mapVenue(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Fetch limited featured venues for homepage
    public List<VenueModel> findFeatured(int limit) {

        List<VenueModel> list = new ArrayList<>();

        String sql =
                "SELECT * FROM venue " +
                        "WHERE status='Active' " +
                        "ORDER BY venue_id DESC " +
                        "LIMIT ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(mapVenue(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Insert new venue into database Alka
    public boolean insert(VenueModel venue) {

        String sql =
                "INSERT INTO venue " +
                        "(venue_name, venue_location, capacity, venue_type, " +
                        "contact_number, venue_image, status, venue_charge, " +
                        "description, features) " +
                        "VALUES (?, ?, ?, ?, ?, ?, 'Active', ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Fill common venue fields
            fillVenue(ps, venue);

            ps.setDouble(7, venue.getVenueCharge());
            ps.setString(8, venue.getDescription());
            ps.setString(9, venue.getFeatures());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Update existing active venue Alka
    public boolean update(VenueModel venue) {

        String sql =
                "UPDATE venue " +
                        "SET venue_name=?, " +
                        "venue_location=?, " +
                        "capacity=?, " +
                        "venue_type=?, " +
                        "contact_number=?, " +
                        "venue_image=?, " +
                        "venue_charge=?, " +
                        "description=?, " +
                        "features=? " +
                        "WHERE venue_id=? " +
                        "AND status='Active'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Fill common venue fields
            fillVenue(ps, venue);

            ps.setDouble(7, venue.getVenueCharge());
            ps.setString(8, venue.getDescription());
            ps.setString(9, venue.getFeatures());
            ps.setInt(10, venue.getVenueId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Soft delete venue by marking it Inactive
    public boolean delete(int id) {

        String sql =
                "UPDATE venue " +
                        "SET status='Inactive' " +
                        "WHERE venue_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Count total active venues
    public int count() {

        String sql =
                "SELECT COUNT(*) " +
                        "FROM venue " +
                        "WHERE status='Active'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;

        } catch (Exception e) {

            return 0;
        }
    }

    // Fill common venue values into PreparedStatement
    private void fillVenue(PreparedStatement ps,
                           VenueModel venue)
            throws SQLException {

        ps.setString(1, venue.getVenueName());
        ps.setString(2, venue.getVenueLocation());
        ps.setInt(3, venue.getCapacity());
        ps.setString(4, venue.getVenueType());
        ps.setString(5, venue.getContactNumber());
        ps.setString(6, venue.getVenueImage());
    }

    // Convert ResultSet row into VenueModel object
    private VenueModel mapVenue(ResultSet rs)
            throws SQLException {

        VenueModel venue = new VenueModel();

        venue.setVenueId(rs.getInt("venue_id"));
        venue.setVenueName(rs.getString("venue_name"));
        venue.setVenueLocation(rs.getString("venue_location"));
        venue.setCapacity(rs.getInt("capacity"));
        venue.setVenueType(rs.getString("venue_type"));
        venue.setContactNumber(rs.getString("contact_number"));
        venue.setVenueImage(rs.getString("venue_image"));
        venue.setStatus(rs.getString("status"));
        venue.setVenueCharge(rs.getDouble("venue_charge"));
        venue.setDescription(rs.getString("description"));
        venue.setFeatures(rs.getString("features"));

        return venue;
    }

    // Search venues using location, type, and capacity filters
    public List<VenueModel> searchVenues(String location,
                                         String eventType,
                                         String capacityRange) {

        List<VenueModel> list = new ArrayList<>();

        StringBuilder sql =
                new StringBuilder(
                        "SELECT * FROM venue " +
                                "WHERE status='Active'"
                );

        // Filter by venue location
        if (location != null
                && !location.trim().isEmpty()) {

            sql.append(" AND venue_location LIKE ?");
        }

        // Filter by event/venue type
        if (eventType != null
                && !eventType.trim().isEmpty()) {

            sql.append(" AND venue_type = ?");
        }

        // Filter by capacity range
        if (capacityRange != null
                && !capacityRange.trim().isEmpty()) {

            if (capacityRange.equals("50-100")) {

                sql.append(" AND capacity BETWEEN 50 AND 100");

            } else if (capacityRange.equals("100-500")) {

                sql.append(" AND capacity BETWEEN 100 AND 500");

            } else if (capacityRange.equals("500+")) {

                sql.append(" AND capacity >= 500");
            }
        }

        sql.append(" ORDER BY venue_id DESC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql.toString())) {

            int index = 1;

            // Set location parameter dynamically
            if (location != null
                    && !location.trim().isEmpty()) {

                ps.setString(
                        index++,
                        "%" + location.trim() + "%"
                );
            }

            // Set event type parameter dynamically
            if (eventType != null
                    && !eventType.trim().isEmpty()) {

                ps.setString(
                        index++,
                        eventType.trim()
                );
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(mapVenue(rs));
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // Search venues from admin panel using keyword
    public List<VenueModel> searchAdminVenues(String keyword) {

        List<VenueModel> list = new ArrayList<>();

        String sql = """
        SELECT * FROM venue
        WHERE status='Active'
        AND (
            CAST(venue_id AS CHAR) LIKE ?
            OR venue_name LIKE ?
            OR venue_location LIKE ?
            OR venue_type LIKE ?
            OR contact_number LIKE ?
            OR CAST(capacity AS CHAR) LIKE ?
        )
        ORDER BY venue_id DESC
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
            ps.setString(6, search);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(mapVenue(rs));
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}