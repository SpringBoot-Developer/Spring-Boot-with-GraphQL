package com.graphql.model;

public record CreateUserInput(String name, String phone, String email, String password) {
}