package com.tns.onlineshopping.entities;

import java.util.List;

public class Order {
    private static int nextOrderId = 1;
    private int orderId; // Unique identifier
    private Customer customer; // Many-to-One
    private List<ProductQuantityPair> products; // Many-to-Many with Product
    private String status; // e.g., "Pending", "Completed"

    public Order(Customer customer, List<ProductQuantityPair> products) {
        this.orderId = nextOrderId++;
        this.customer = customer;
        this.products = products;
        this.status = "Pending"; // Default status
    }

    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<ProductQuantityPair> getProducts() {
        return products;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID: ").append(orderId)
          .append(", Customer: ").append(customer.getUsername())
          .append(", Status: ").append(status).append("\n");
        for (ProductQuantityPair pair : products) {
            sb.append("Product: ").append(pair.getProduct().getName())
              .append(", Quantity: ").append(pair.getQuantity()).append("\n");
        }
        return sb.toString();
    }
}