package com.issuetracker.service.impl;

import com.issuetracker.dao.UserDAO;
import com.issuetracker.exception.AuthenticationException;
import com.issuetracker.exception.UserNotFoundException;
import com.issuetracker.model.User;
import com.issuetracker.service.UserService;
import com.issuetracker.util.DateTimeUtil;
import com.issuetracker.util.Validator;

import java.util.List;

public class UserServiceImpl implements UserService {

    private final UserDAO userDAO;

    public UserServiceImpl(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @Override
    public User registerUser(String name, String email, String password) {
        Validator.validateEmail(email);
        Validator.validatePassword(password);

        userDAO.findByEmail(email).ifPresent(u -> {
            throw new IllegalArgumentException("Email already registered");
        });

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setCreatedAt(DateTimeUtil.now());

        return userDAO.saveUser(user);
    }

    @Override
    public User login(String email, String password) {
        return userDAO.findByEmail(email)
                .filter(u -> u.getPassword().equals(password))
                .orElseThrow(() -> new AuthenticationException("Invalid email or password"));
    }

    @Override
    public User getUserById(Long id) {
        return userDAO.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + id));
    }

    @Override
    public List<User> listAllUsers() {
        return userDAO.getAllUsers();
    }
}
