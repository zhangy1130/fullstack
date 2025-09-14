package com.example.demo.entities;

import java.util.List;

public class Order {
    private String orderId;
    private String message;
    private List<OrderItem> items;
    private Double totalAmount;
    //status
    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Order(String orderId, String message, List<OrderItem> items, Double totalAmount) {
            this.orderId = orderId;
            this.message = message;
            this.items = items;
            this.totalAmount = totalAmount;
        }

}