package com.dao;

import com.model.ServiceModel;
import com.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAO {

    // Fetch all services from database
    public List<ServiceModel> getAllServices() {

        List<ServiceModel> list = new ArrayList<>();

        String sql =
                "SELECT * FROM service " +
                        "ORDER BY service_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Convert each database row into ServiceModel object
            while (rs.next()) {

                ServiceModel s = mapService(rs);

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Fetch single service by service id
    public ServiceModel findById(int serviceId) {

        ServiceModel service = null;

        String sql =
                "SELECT * FROM service " +
                        "WHERE service_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, serviceId);

            try (ResultSet rs = ps.executeQuery()) {

                // Return service if found
                if (rs.next()) {
                    service = mapService(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return service;
    }

    // Insert new service into database
    public void insert(ServiceModel service) {

        String sql =
                "INSERT INTO service(service_name, price) " +
                        "VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, service.getServiceName());
            ps.setDouble(2, service.getPrice());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update existing service details
    public void update(ServiceModel service) {

        String sql =
                "UPDATE service " +
                        "SET service_name = ?, price = ? " +
                        "WHERE service_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, service.getServiceName());
            ps.setDouble(2, service.getPrice());
            ps.setInt(3, service.getServiceId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search services by service name
    public List<ServiceModel> searchServices(String keyword) {

        List<ServiceModel> list = new ArrayList<>();

        String sql =
                "SELECT * FROM service " +
                        "WHERE service_name LIKE ? " +
                        "ORDER BY service_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Search keyword with wildcard
            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {

                // Convert matched rows into ServiceModel objects
                while (rs.next()) {

                    ServiceModel s = mapService(rs);

                    list.add(s);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void delete(int serviceId) {

        String deleteBookingServiceSql =
                "DELETE FROM booking_service WHERE service_id = ?";

        String deleteServiceSql =
                "DELETE FROM service WHERE service_id = ?";

        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(deleteBookingServiceSql)) {
                ps.setInt(1, serviceId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(deleteServiceSql)) {
                ps.setInt(1, serviceId);
                ps.executeUpdate();
            }

            conn.commit();

        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Convert ResultSet row into ServiceModel object
    private ServiceModel mapService(ResultSet rs)
            throws Exception {

        ServiceModel s = new ServiceModel();

        s.setServiceId(rs.getInt("service_id"));
        s.setServiceName(rs.getString("service_name"));
        s.setPrice(rs.getDouble("price"));

        return s;
    }
}