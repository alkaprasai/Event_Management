package com.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class SessionUtil {

    // Session duration for 1 week
    public static final int ONE_WEEK = 7 * 24 * 60 * 60;


    // Create user session after successful login
    public static void createUserSession(HttpServletRequest request,
                                         int userId,
                                         String fullName,
                                         String email) {

        HttpSession session = request.getSession(true);

        // Keep session active for 1 week
        session.setMaxInactiveInterval(ONE_WEEK);

        // Store logged-in user details in session
        session.setAttribute("userId", userId);
        session.setAttribute("fullName", fullName);
        session.setAttribute("userEmail", email);
    }


    // Check whether user is logged in
    public static boolean isUserLoggedIn(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        return session != null
                && session.getAttribute("userId") != null;
    }


    // Fetch logged-in user id from session
    public static Integer getUserId(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        // Return null if session or user id does not exist
        if (session == null
                || session.getAttribute("userId") == null) {

            return null;
        }

        return Integer.parseInt(
                session.getAttribute("userId").toString()
        );
    }


    // Destroy user session during logout
    public static void destroySession(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        // Invalidate existing session
        if (session != null) {
            session.invalidate();
        }
    }
}