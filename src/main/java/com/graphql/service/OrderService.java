package com.graphql.service;


import com.graphql.model.Order;

import java.util.List;

public interface OrderService {

    Order createOrder(Order order);
    List<Order> getAllOrders();
    Order getOrder(int orderId);
    boolean deleteOrder(int orderId);


}