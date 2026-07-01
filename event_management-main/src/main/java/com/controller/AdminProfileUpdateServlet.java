package com.controller;

import com.model.UserModel;
import com.service.AdminAccountService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.File;
import java.io.IOException;

@WebServlet("/admin/update-profile")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024
)
public class AdminProfileUpdateServlet extends HttpServlet {

    // Service for admin profile update logic
    private final AdminAccountService adminService = new AdminAccountService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // Get existing session
        HttpSession session = request.getSession(false);

        // If admin is not logged in, redirect to login
        if (session == null || session.getAttribute("admin") == null) {

            response.sendRedirect(request.getContextPath() + "/login-a");
            return;
        }

        // Get logged-in admin
        UserModel admin = (UserModel) session.getAttribute("admin");

        // Get form values
        String fullName = request.getParameter("fullName");

        String email = request.getParameter("email");

        String phone = request.getParameter("phone");

        String address = request.getParameter("address");

        // Keep old image by default
        String profilePic = admin.getProfilePic();

        // Get uploaded image
        Part filePart = request.getPart("profileImage");

        // Upload new image if selected
        if (filePart != null &&
                filePart.getSubmittedFileName() != null &&
                !filePart.getSubmittedFileName().isEmpty()) {

            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";

            File uploadDir =
                    new File(uploadPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();

            filePart.write(uploadPath + File.separator + fileName);

            profilePic = "uploads/" + fileName;
        }

        // Set updated values into admin model
        admin.setFullName(fullName);
        admin.setEmail(email);
        admin.setPhone(phone);
        admin.setAddress(address);
        admin.setProfilePic(profilePic);

        // Update database through service
        boolean updated = adminService.updateProfile(admin);

        if (updated) {

            // Refresh session data
            session.setAttribute("admin", admin);

            response.sendRedirect(request.getContextPath() + "/admin/profile");

        } else {

            request.setAttribute("error", "Profile update failed.");

            request.setAttribute("adminProfile", admin);

            request.getRequestDispatcher("/WEB-INF/jsp_a/profile.jsp").forward(request, response);
        }
    }
}