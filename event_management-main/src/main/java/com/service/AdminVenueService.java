package com.service;

import com.dao.AdminVenueDAO;
import com.model.VenueModel;
import java.util.List;
//
public class AdminVenueService {

    private final AdminVenueDAO venueDAO = new AdminVenueDAO();

    public List<VenueModel> findAll() {
        return venueDAO.findAll();
    }

    public VenueModel findById(int id) {
        return venueDAO.findById(id);
    }

    public List<VenueModel> findFeatured(int limit) {
        return venueDAO.findFeatured(limit);
    }

    public boolean save(VenueModel venue) {
        if (venue.getVenueId() > 0) {
            return venueDAO.update(venue);
        }
        return venueDAO.insert(venue);
    }

    public boolean delete(int id) {
        return venueDAO.delete(id);
    }

    public int count() {
        return venueDAO.count();
    }

    public List<VenueModel> searchVenues(String location, String eventType, String capacity) {
        return venueDAO.searchVenues(location, eventType, capacity);
    }

    public List<VenueModel> searchAdminVenues(String keyword) {
        return venueDAO.searchAdminVenues(keyword);
    }
}