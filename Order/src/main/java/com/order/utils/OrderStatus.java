package com.order.utils;

public enum OrderStatus {

    PENDING("Pending"),
    CANCELLED("Cancelled"),
    DELIVERED("Delivered"),
    ORDER_PLACED("Order Placed");

    private String status;

    OrderStatus(String status) {
        this.status = status;
    }
}
