package com.controller;

import com.model.UserModel;
import com.service.UserAccountService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Profile")
public class UserProfileServlet extends HttpServlet {

    // Service for user account operations
    private final UserAccountService userService =
            new UserAccountService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null) {
            response.sendRedirect(
                    request.getContextPath()
                            + "/Login"
            );
            return;
        }

        UserModel user =
                (UserModel) session.getAttribute("user");

        if (user == null &&
                session.getAttribute("userId") != null) {

            try {

                int userId =
                        Integer.parseInt(
                                session.getAttribute("userId")
                                        .toString()
                        );

                user =
                        userService.getUserById(userId);

                if (user != null) {
                    session.setAttribute(
                            "user",
                            user
                    );
                }

            } catch (Exception e) {

                response.sendRedirect(
                        request.getContextPath()
                                + "/Login"
                );
                return;
            }
        }

        if (user == null) {
            response.sendRedirect(
                    request.getContextPath()
                            + "/Login"
            );
            return;
        }

        Object success =
                session.getAttribute("success");

        Object error =
                session.getAttribute("error");

        if (success != null) {
            request.setAttribute("success", success);
            session.removeAttribute("success");
        }

        if (error != null) {
            request.setAttribute("error", error);
            session.removeAttribute("error");
        }

        request.setAttribute(
                "user",
                user
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/Profile.jsp"
        ).forward(request, response);
    }
}