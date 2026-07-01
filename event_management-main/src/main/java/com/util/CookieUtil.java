package com.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CookieUtil {

    // Cookie duration for 1 week
    public static final int ONE_WEEK = 7 * 24 * 60 * 60;


    // Create and add login cookie for user
    public static void addUserCookie(HttpServletRequest request,
                                     HttpServletResponse response,
                                     int userId) {

        Cookie cookie =
                new Cookie(
                        "event_user_id",
                        String.valueOf(userId)
                );

        // Keep cookie active for 1 week
        cookie.setMaxAge(ONE_WEEK);

        // Prevent JavaScript access for better security
        cookie.setHttpOnly(true);

        // Make cookie available inside project context
        cookie.setPath(
                request.getContextPath().isEmpty()
                        ? "/"
                        : request.getContextPath()
        );

        response.addCookie(cookie);
    }


    // Fetch specific cookie value using cookie name
    public static String getCookieValue(HttpServletRequest request,
                                        String cookieName) {

        Cookie[] cookies = request.getCookies();

        // Return null if no cookies exist
        if (cookies == null) {
            return null;
        }

        // Search matching cookie name
        for (Cookie cookie : cookies) {

            if (cookieName.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }

        return null;
    }


    // Delete user login cookie during logout
    public static void deleteUserCookie(HttpServletRequest request,
                                        HttpServletResponse response) {

        Cookie cookie =
                new Cookie("event_user_id", "");

        // Expire cookie immediately
        cookie.setMaxAge(0);

        // Apply same project path used during creation
        cookie.setPath(
                request.getContextPath().isEmpty()
                        ? "/"
                        : request.getContextPath()
        );

        response.addCookie(cookie);
    }
}