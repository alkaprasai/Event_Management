package com.service;

import com.dao.UserActivityDAO;
import com.model.ActivityModel;
import java.util.List;
//
public class UserActivityService {

    private final UserActivityDAO activityDAO = new UserActivityDAO();

    public List<ActivityModel> getUserActivities(int userId) {
        return activityDAO.getUserActivities(userId);
    }

    public boolean isUserBooking(int bookingId, int userId) {
        return activityDAO.isUserBooking(bookingId, userId);
    }
}