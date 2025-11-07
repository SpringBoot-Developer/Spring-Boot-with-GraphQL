package com.graphql.controller;

import com.graphql.model.CreateOrderInput;
import com.graphql.model.Order;
import com.graphql.model.User;
import com.graphql.service.OrderService;
import com.graphql.service.UserService;
import graphql.GraphqlErrorException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class OrderController {
    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);


    @Autowired
    UserService userService;

    @Autowired
    OrderService orderService;

    @MutationMapping
    public Order createOrder(@Argument("input") CreateOrderInput orderInput) {
        logger.info("Entering createOrder method.");
        User user = userService.getUser(orderInput.userId());
        /*if (user == null) {
            throw GraphqlErrorException.newErrorException()
                    .message("User not found !!")
                    .build();
        }*/
        Order order = Order.builder()
                .detail(orderInput.detail())
                .address(orderInput.address())
                .price(orderInput.price())
                .user(user).build();
        return orderService.createOrder(order);
    }

    @QueryMapping(name = "getOrders")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @QueryMapping(name = "getOrder")
    public Order getOrderById(@Argument int orderId) {
        return orderService.getOrder(orderId);
    }

    @MutationMapping(name = "deleteOrder")
    public boolean deleteOderById(@Argument int orderId) {
        return orderService.deleteOrder(orderId);
    }
}