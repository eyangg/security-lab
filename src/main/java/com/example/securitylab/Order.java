package com.example.securitylab;

public class Order {
    private int orderId;
    private String ownerId;
    private String productName;
    private int price;

    public Order(int orderId, String ownerId, String productName, int price) {
        this.orderId = orderId;
        this.ownerId = ownerId;
        this.productName = productName;
        this.price = price;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getProductName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }
}