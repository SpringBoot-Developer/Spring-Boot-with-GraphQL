package com.graphql.controller;

import com.graphql.model.CreateUserInput;
import com.graphql.model.User;
import com.graphql.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    UserService userService;

    @MutationMapping
    public User createUser(@Argument("input") CreateUserInput userInput) {
        logger.info("Entering createUser method.");
        User user = User.builder()
                .name(userInput.name())
                .phone(userInput.phone())
                .email(userInput.email())
                .password(userInput.password()).build();
        return userService.createUser(user);
    }

    @QueryMapping(name = "getUsers")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @QueryMapping(name = "getUser")
    public User getUserById(@Argument int userId) {
        return userService.getUser(userId);
    }

    @MutationMapping(name = "deleteUser")
    public boolean deleteUserById(@Argument int userId) {
        return userService.deleteUser(userId);
    }
}