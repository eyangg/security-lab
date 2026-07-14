package com.example.securitylab;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderRepository {

    private static final Map<Integer, Order> ORDERS = new HashMap<>();

    static {
        ORDERS.put(1001, new Order(1001, "alice", "노트북", 1500000));
        ORDERS.put(1002, new Order(1002, "bob", "스마트폰", 900000));
    }

    public static Order findByOrderId(int orderId) {
        return ORDERS.get(orderId);
    }

    public static List<Order> findByOwnerId(String ownerId) {
        List<Order> result = new ArrayList<>();

        for (Order order : ORDERS.values()) {
            if (order.getOwnerId().equals(ownerId)) {
                result.add(order);
            }
        }

        return result;
    }
}