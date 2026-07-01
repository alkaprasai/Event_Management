package com.controller;

import com.model.ActivityModel;
import com.service.UserActivityService;
import com.util.SessionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/Activity")
public class UserActivityServlet extends HttpServlet {

    // Service for user activity operations
    private final UserActivityService activityService =
            new UserActivityService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get logged-in user id
        Integer userId =
                SessionUtil.getUserId(request);

        // Redirect if user is not logged in
        if (userId == null) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/Login"
            );
            return;
        }

        // Fetch activities of current user
        List<ActivityModel> activities =
                activityService.getUserActivities(
                        userId
                );

        // Send activities to JSP
        request.setAttribute(
                "activities",
                activities
        );

        // Forward to activity page
        request.getRequestDispatcher(
                "/WEB-INF/views/Activity.jsp"
        ).forward(request, response);
    }
}