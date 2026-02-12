package com.issuetracker.service;

import com.issuetracker.model.User;

import java.util.List;

public interface UserService {
    User registerUser(String name, String email, String password);
    User login(String email, String password);
    User getUserById(Long id);
    List<User> listAllUsers();
}
