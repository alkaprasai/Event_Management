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

@WebServlet("/UpdateProfile")
@MultipartConfig
public class UserUpdateProfileServlet extends HttpServlet {

    // Service for user account/profile logic
    private final UserAccountService userService =
            new UserAccountService();

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session =
                req.getSession(false);

        if (session == null ||
                session.getAttribute("user") == null) {

            resp.sendRedirect(
                    req.getContextPath()
                            + "/Login"
            );
            return;
        }

        UserModel sessionUser =
                (UserModel) session.getAttribute("user");

        String fullName =
                req.getParameter("fullName");

        String email =
                req.getParameter("email");

        String phone =
                req.getParameter("phone");

        String gender =
                req.getParameter("gender");

        String address =
                req.getParameter("address");

        if (fullName == null || fullName.trim().isEmpty()) {
            fullName = sessionUser.getFullName();
        }

        if (email == null || email.trim().isEmpty()) {
            email = sessionUser.getEmail();
        }

        if (phone == null || phone.trim().isEmpty()) {
            phone = sessionUser.getPhone();
        }

        if (gender == null || gender.trim().isEmpty()) {
            gender = sessionUser.getGender();
        }

        if (address == null || address.trim().isEmpty()) {
            address = sessionUser.getAddress();
        }

        String profilePic =
                sessionUser.getProfilePic();

        Part filePart =
                req.getPart("profilePic");

        if (filePart != null &&
                filePart.getSize() > 0) {

            String submittedFileName =
                    Paths.get(
                                    filePart.getSubmittedFileName()
                            )
                            .getFileName()
                            .toString();

            String newFileName =
                    System.currentTimeMillis()
                            + "_"
                            + submittedFileName;

            String uploadPath =
                    req.getServletContext()
                            .getRealPath("/uploads");

            File uploadDir =
                    new File(uploadPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            filePart.write(
                    uploadPath
                            + File.separator
                            + newFileName
            );

            profilePic = newFileName;
        }

        UserModel user =
                new UserModel();

        user.setUserId(sessionUser.getUserId());
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setGender(gender);
        user.setAddress(address);
        user.setProfilePic(profilePic);
        user.setRole(sessionUser.getRole());
        user.setPassword(sessionUser.getPassword());

        boolean updated =
                userService.updateUser(user);

        if (updated) {

            session.setAttribute("user", user);
            session.setAttribute(
                    "success",
                    "Profile updated successfully!"
            );
            session.removeAttribute("error");

        } else {

            session.setAttribute(
                    "error",
                    "Profile update failed!"
            );
            session.removeAttribute("success");
        }

        resp.sendRedirect(
                req.getContextPath()
                        + "/Profile"
        );
    }
}