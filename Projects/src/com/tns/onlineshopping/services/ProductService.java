package com.tns.onlineshopping.services;

import com.tns.onlineshopping.entities.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductService {
    private List<Product> productList;

    public ProductService() {
        this.productList = new ArrayList<>();
    }

    public void addProduct(Product product) {
        productList.add(product);
    }

    public void removeProduct(int productId) {
        productList.removeIf(product -> product.getProductId() == productId);
    }

    public List<Product> getProducts() {
        return productList;
    }

    public Product getProductById(int productId) {
        return productList.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst()
                .orElse(null);
    }
    
    // Method to update a product's stock quantity. Required for order placement logic
    public boolean updateStock(int productId, int quantityChange) {
        Product product = getProductById(productId);
        if (product != null) {
            int newStock = product.getStockQuantity() + quantityChange;
            if (newStock >= 0) {
                product.setStockQuantity(newStock);
                return true;
            }
        }
        return false;
    }
}