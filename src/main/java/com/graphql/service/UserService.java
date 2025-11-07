package com.graphql.service;

import com.graphql.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);
    List<User> getAllUsers();
    User getUser(int userId);
    boolean deleteUser(int userId);
}