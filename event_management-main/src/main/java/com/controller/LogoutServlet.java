package com.controller;

import com.util.CookieUtil;
import com.util.SessionUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/Logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        // Destroy current user session
        SessionUtil.destroySession(request);

        // Remove saved login cookie
        CookieUtil.deleteUserCookie(
                request,
                response
        );

        // Redirect user to login page
        response.sendRedirect(
                request.getContextPath()
                        + "/Login"
        );
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        // Reuse same logout logic
        doGet(request, response);
    }
}