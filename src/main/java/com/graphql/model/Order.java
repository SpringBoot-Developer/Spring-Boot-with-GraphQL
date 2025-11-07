package com.graphql.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderId;
    private String detail;
    private String address;
    private int price;

    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;
}