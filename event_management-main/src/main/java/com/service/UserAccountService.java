package com.service;

import com.dao.UserDAO;
import com.model.UserModel;
import com.util.PasswordUtil;
//
public class UserAccountService {

    private final UserDAO userDAO = new UserDAO();

    public boolean registerUser(UserModel user) {

        String hashedPassword =
                PasswordUtil.hashPassword(user.getPassword());

        user.setPassword(hashedPassword);

        return userDAO.registerUser(user);
    }

    public boolean emailExists(String email) {
        return userDAO.emailExists(email.trim().toLowerCase());
    }

    public boolean phoneExists(String phone) {
        return userDAO.phoneExists(phone.trim());
    }

    public boolean nameExists(String fullName) {
        return userDAO.nameExists(fullName);
    }

    public boolean isValidEmail(String email) {
        return email != null
                && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public boolean isValidPhone(String phone) {
        return phone != null
                && phone.matches("^[0-9]{10}$");
    }

    public UserModel getUserByEmail(String email) {
        return userDAO.getUserByEmail(email.trim().toLowerCase());
    }

    public UserModel getUserById(int userId) {
        return userDAO.getUserById(userId);
    }

    public boolean isProfileComplete(int userId) {
        return userDAO.isProfileComplete(userId);
    }

    public boolean updateUser(UserModel user) {
        return userDAO.updateUser(user);
    }

    public UserModel authenticate(String email, String password) {

        if (email == null || password == null) {
            return null;
        }

        UserModel user =
                userDAO.getUserByEmail(email.trim().toLowerCase());

        if (user == null || user.getPassword() == null) {
            return null;
        }

        boolean matched =
                PasswordUtil.checkPassword(
                        password,
                        user.getPassword()
                );

        return matched ? user : null;
    }

    public UserModel authenticateAdmin(String email, String password) {

        UserModel user =
                authenticate(email, password);

        if (user != null
                && "admin".equalsIgnoreCase(user.getRole())) {
            return user;
        }

        return null;
    }
}