package com.tns.onlineshopping.services;

import com.tns.onlineshopping.entities.Order;
import com.tns.onlineshopping.entities.Product;
import com.tns.onlineshopping.entities.ProductQuantityPair;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private List<Order> orderList;
    private ProductService productService;

    // Constructor to initialize with ProductService (assumed dependency for stock update)
    public OrderService(ProductService productService) {
        this.orderList = new ArrayList<>();
        productService = productService;
    }

    public void placeOrder(Order order) {
        // A minimal check before placing the order
        // Real-world would involve complex transaction management
        orderList.add(order);
    }

    public void updateOrderStatus(int orderId, String status) {
        Order order = getOrder(orderId);
        if (order != null) {
            String currentStatus = order.getStatus();

            if ("Completed".equalsIgnoreCase(status) && "Pending".equalsIgnoreCase(currentStatus)) {
                // Logic to reduce stock for each product in the order
                boolean allStockAvailable = true;
                for (ProductQuantityPair pair : order.getProducts()) {
                    Product product = pair.getProduct();
                    int quantity = pair.getQuantity();
                    if (product.getStockQuantity() < quantity) {
                        System.out.println("Insufficient stock for product: " + product.getName());
                        allStockAvailable = false;
                        break;
                    }
                }
                
                if (allStockAvailable) {
                    for (ProductQuantityPair pair : order.getProducts()) {
                        Product product = pair.getProduct();
                        int quantity = pair.getQuantity();
                        product.setStockQuantity(product.getStockQuantity() - quantity); // Reduce stock
                    }
                    order.setStatus(status); // Update status only after successful stock reduction
                }

            } else if ("Delivered".equalsIgnoreCase(status) && "Completed".equalsIgnoreCase(currentStatus)) {
                // Only update the status to Delivered, no stock adjustment needed [cite: 581]
                order.setStatus(status);

            } else if ("Cancelled".equalsIgnoreCase(status)) {
                if ("Completed".equalsIgnoreCase(currentStatus) || "Pending".equalsIgnoreCase(currentStatus)) {
                    // Logic to return stock to inventory for each product
                    for (ProductQuantityPair pair : order.getProducts()) {
                        Product product = pair.getProduct();
                        int quantity = pair.getQuantity();
                        product.setStockQuantity(product.getStockQuantity() + quantity); // Return stock
                    }
                    order.setStatus(status);
                } else {
                    System.out.println("Cannot cancel an order with status: " + currentStatus);
                }
            } else {
                System.out.println("Invalid status transition or order status. Current status: " + currentStatus);
            }
        } else {
            System.out.println("Order not found with ID: " + orderId);
        }
    }

    public Order getOrder(int orderId) {
        return orderList.stream()
                .filter(order -> order.getOrderId() == orderId)
                .findFirst()
                .orElse(null);
    }

    public List<Order> getOrders() {
        return orderList;
    }
}