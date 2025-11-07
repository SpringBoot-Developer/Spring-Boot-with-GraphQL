package com.graphql.model;

public record CreateOrderInput(String detail, String address, Integer price, Integer userId) {
}