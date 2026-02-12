package com.issuetracker.dao;

import com.issuetracker.model.User;

import java.util.List;
import java.util.Optional;

public interface UserDAO {
    User saveUser(User user);
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
    List<User> getAllUsers();
    boolean deleteUser(Long id);
}
