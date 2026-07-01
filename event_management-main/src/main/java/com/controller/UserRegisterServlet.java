package com.controller;

import com.model.UserModel;
import com.service.UserAccountService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

@WebServlet("/Register")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024
)
public class UserRegisterServlet extends HttpServlet {

    // Service for user account operations
    private final UserAccountService userService =
            new UserAccountService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/Register.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String firstName =
                trim(request.getParameter("firstName"));

        String lastName =
                trim(request.getParameter("lastName"));

        String fullName =
                firstName + " " + lastName;

        String email =
                trim(request.getParameter("email")).toLowerCase();

        String phone =
                trim(request.getParameter("phone"));

        String gender =
                trim(request.getParameter("gender"));

        String address =
                trim(request.getParameter("address"));

        String password =
                request.getParameter("password");

        String confirmPassword =
                request.getParameter("confirmPassword");

        // Validate empty fields
        if (firstName.isEmpty()
                || lastName.isEmpty()
                || email.isEmpty()
                || phone.isEmpty()
                || gender.isEmpty()
                || address.isEmpty()
                || password == null
                || password.trim().isEmpty()
                || confirmPassword == null
                || confirmPassword.trim().isEmpty()) {

            setMessage(
                    request,
                    "All fields are required.",
                    "error"
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Register"
            );

            return;
        }

        if (!userService.isValidEmail(email)) {

            setMessage(
                    request,
                    "Please enter a valid email address.",
                    "error"
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Register"
            );

            return;
        }

        if (!userService.isValidPhone(phone)) {

            setMessage(
                    request,
                    "Phone number must contain exactly 10 digits only.",
                    "error"
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Register"
            );

            return;
        }

        // Validate password match
        if (!password.equals(confirmPassword)) {

            setMessage(
                    request,
                    "Passwords do not match!",
                    "error"
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Register"
            );

            return;
        }

        // Email validation
        if (userService.emailExists(email)) {

            setMessage(
                    request,
                    "Email already exists!",
                    "error"
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Register"
            );

            return;
        }

        // Phone validation
        if (userService.phoneExists(phone)) {

            setMessage(
                    request,
                    "Phone already exists!",
                    "error"
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Register"
            );

            return;
        }

        // Name validation
        if (userService.nameExists(fullName)) {

            setMessage(
                    request,
                    "Name already exists!",
                    "error"
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Register"
            );

            return;
        }

        String profilePicName = null;

        // Upload profile image
        try {

            Part filePart =
                    request.getPart("profilePic");

            if (filePart != null &&
                    filePart.getSize() > 0) {

                String originalFileName =
                        Paths.get(
                                        filePart.getSubmittedFileName()
                                )
                                .getFileName()
                                .toString();

                String uploadPath =
                        getServletContext()
                                .getRealPath("/uploads");

                File uploadDir =
                        new File(uploadPath);

                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }

                profilePicName =
                        System.currentTimeMillis()
                                + "_"
                                + originalFileName;

                filePart.write(
                        uploadPath
                                + File.separator
                                + profilePicName
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            setMessage(
                    request,
                    "Profile picture upload failed.",
                    "error"
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Register"
            );

            return;
        }

        // Create user object
        UserModel user =
                new UserModel();

        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setGender(gender);
        user.setAddress(address);
        user.setProfilePic(profilePicName);
        user.setPassword(password);
        user.setRole("user");

        // Register user through service layer
        boolean saved =
                userService.registerUser(user);

        if (saved) {

            HttpSession session =
                    request.getSession();

            session.setAttribute(
                    "success",
                    "Registration successful. Please login."
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Login"
            );

        } else {

            setMessage(
                    request,
                    "Registration failed!",
                    "error"
            );

            response.sendRedirect(
                    request.getContextPath()
                            + "/Register"
            );
        }
    }

    private String trim(String s) {

        return s == null
                ? ""
                : s.trim();
    }

    private void setMessage(HttpServletRequest request,
                            String message,
                            String type) {

        HttpSession session =
                request.getSession();

        session.setAttribute(type, message);
    }
}