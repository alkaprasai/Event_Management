package com.service;

import com.dao.AdminUserDAO;
import com.model.UserModel;
import java.util.List;

public class AdminUserService {

    private final AdminUserDAO userDAO = new AdminUserDAO();

    public List<UserModel> findAll() {
        return userDAO.findAll();
    }

    public boolean updateRole(int userId, String role) {
        return userDAO.updateRole(userId, role);
    }

    public int count() {
        return userDAO.count();
    }

    public List<UserModel> searchUsers(String keyword) {
        return userDAO.searchUsers(keyword);
    }
}