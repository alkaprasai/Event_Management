package com.controller;

import com.model.UserModel;
import com.service.UserAccountService;
import com.util.CookieUtil;
import com.util.SessionUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Login")
public class UserLoginServlet extends HttpServlet {

    private final UserAccountService userService =
            new UserAccountService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {

            Object success = session.getAttribute("success");

            if (success != null) {
                request.setAttribute("success", success);
                session.removeAttribute("success");
            }
        }

        request.getRequestDispatcher(
                "/WEB-INF/views/Login.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException, ServletException {

        request.setCharacterEncoding("UTF-8");

        String email = trim(request.getParameter("email")).toLowerCase();
        String password = request.getParameter("password");

        request.setAttribute("loginEmail", email);

        if (email.isEmpty()
                || password == null
                || password.trim().isEmpty()) {

            request.setAttribute(
                    "error",
                    "Email and password are required."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/Login.jsp"
            ).forward(request, response);

            return;
        }

        if (!userService.isValidEmail(email)) {

            request.setAttribute(
                    "error",
                    "Please enter a valid email address."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/Login.jsp"
            ).forward(request, response);

            return;
        }

        UserModel user =
                userService.authenticate(email, password);

        if (user != null) {

            SessionUtil.createUserSession(
                    request,
                    user.getUserId(),
                    user.getFullName(),
                    user.getEmail()
            );

            HttpSession session =
                    request.getSession();

            session.setAttribute("user", user);
            session.setAttribute("userId", user.getUserId());
            session.setAttribute("fullName", user.getFullName());
            session.setAttribute("userEmail", user.getEmail());
            session.setAttribute("userRole", user.getRole());
            session.setAttribute("profilePic", user.getProfilePic());

            CookieUtil.addUserCookie(
                    request,
                    response,
                    user.getUserId()
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/index"
            );

            return;
        }

        request.setAttribute(
                "error",
                "Invalid email or password."
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/Login.jsp"
        ).forward(request, response);
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}