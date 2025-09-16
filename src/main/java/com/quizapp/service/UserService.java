package com.quizapp.service;

import com.quizapp.dao.UserDAO;
import com.quizapp.model.User;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    public boolean register(String username, String password) {
        if (userDAO.getUserByUsername(username) != null) {
            return false; // already exists
        }
        User user = new User(0, username, password);
        return userDAO.registerUser(user);
    }

    public User login(String username, String password) {
        return userDAO.validateUser(username, password);
    }
}
