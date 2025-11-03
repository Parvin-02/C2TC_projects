package com.tns.onlineshopping.application;

import com.tns.onlineshopping.entities.*;
import com.tns.onlineshopping.services.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OnlineShopping {
    // Services should be initialized in main or a static block
    private static ProductService productService;
    private static CustomerService customerService;
    private static OrderService orderService;
    private static AdminService adminService;

    public static void main(String[] args) {
        // Initialize Services
        productService = new ProductService();
        customerService = new CustomerService();
        // OrderService depends on ProductService for stock updates
        orderService = new OrderService(productService); 
        adminService = new AdminService();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Consume invalid input
                continue;
            }
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1: // Admin Module
                    adminMenu(scanner);
                    break;
                case 2: // Customer Module
                    customerMenu(scanner);
                    break;
                case 3:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // --- Admin Module Methods ---

    private static void adminMenu(Scanner scanner) {
        int adminChoice;
        do {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Products");
            System.out.println("4. Create Admin");
            System.out.println("5. View Admins");
            System.out.println("6. Update Order Status");
            System.out.println("7. View Orders");
            System.out.println("8. Return");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                adminChoice = 0;
                continue;
            }
            adminChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (adminChoice) {
                case 1:
                    addProduct(scanner);
                    break;
                case 2:
                    removeProduct(scanner);
                    break;
                case 3:
                    viewProducts();
                    break;
                case 4:
                    createAdmin(scanner);
                    break;
                case 5:
                    viewAdmins();
                    break;
                case 6:
                    updateOrderStatus(scanner);
                    break;
                case 7:
                    viewOrders();
                    break;
                case 8:
                    System.out.println("Exiting Admin Menu...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (adminChoice != 8);
    }
    
    private static void addProduct(Scanner scanner) {
        System.out.print("Enter Product ID: ");
        int productId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Product Price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int stockQuantity = scanner.nextInt();
        scanner.nextLine(); 

        Product product = new Product(productId, name, price, stockQuantity);
        productService.addProduct(product);
        System.out.println("Product added successfully!");
    }

    private static void removeProduct(Scanner scanner) {
        System.out.print("Enter Product ID: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Product ID must be a number.");
            scanner.nextLine();
            return;
        }
        int productId = scanner.nextInt();
        scanner.nextLine();
        
        productService.removeProduct(productId);
        System.out.println("Product removed successfully!");
    }

    private static void viewProducts() {
        System.out.println("\n--- Products ---");
        List<Product> products = productService.getProducts();
        if (products.isEmpty()) {
            System.out.println("No products in catalog.");
        } else {
            for (Product product : products) {
                System.out.println(product);
            }
        }
    }
    
    private static void createAdmin(Scanner scanner) {
        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        Admin admin = new Admin(userId, username, email);
        adminService.addAdmin(admin);
        System.out.println("Admin created successfully!");
    }

    private static void viewAdmins() {
        System.out.println("\n--- Admins ---");
        List<Admin> admins = adminService.getAdmins();
        if (admins.isEmpty()) {
            System.out.println("No admins registered.");
        } else {
            for (Admin admin : admins) {
                System.out.println("User ID: " + admin.getUserId() + ", Username: " + admin.getUsername() + ", Email: " + admin.getEmail());
            }
        }
    }
    
    private static void updateOrderStatus(Scanner scanner) {
        System.out.print("Enter Order ID: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Order ID must be a number.");
            scanner.nextLine();
            return;
        }
        int orderId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter new status (Pending/Completed/Delivered/Cancelled): ");
        String status = scanner.nextLine();

        orderService.updateOrderStatus(orderId, status);
        System.out.println("Status update attempted for Order ID: " + orderId);
    }
    
    private static void viewOrders() {
        System.out.println("\n--- All Orders ---");
        List<Order> orders = orderService.getOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders placed yet.");
        } else {
            for (Order order : orders) {
                System.out.println(order);
            }
        }
    }


    // --- Customer Module Methods ---

    private static void customerMenu(Scanner scanner) {
        int customerChoice;
        do {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. Create Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Place Order");
            System.out.println("4. View My Orders");
            System.out.println("5. View Products");
            System.out.println("6. Return");
            System.out.print("Choose an option: ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                customerChoice = 0;
                continue;
            }
            customerChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (customerChoice) {
                case 1:
                    createCustomer(scanner);
                    break;
                case 2:
                    viewCustomers();
                    break;
                case 3:
                    placeOrder(scanner);
                    break;
                case 4:
                    viewCustomerOrders(scanner);
                    break;
                case 5:
                    viewProducts();
                    break;
                case 6:
                    System.out.println("Exiting Customer Menu...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (customerChoice != 6);
    }
    
    private static void createCustomer(Scanner scanner) {
        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        Customer customer = new Customer(userId, username, email, address);
        customerService.addCustomer(customer);
        System.out.println("Customer created successfully!");
    }
    
    private static void viewCustomers() {
        System.out.println("\n--- Customers ---");
        List<Customer> customers = customerService.getCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
        } else {
            for (Customer customer : customers) {
                System.out.println("User ID: " + customer.getUserId() + ", Username: " + customer.getUsername() + ", Email: " + customer.getEmail() + ", Address: " + customer.getAddress());
            }
        }
    }

    private static void placeOrder(Scanner scanner) {
        System.out.print("Enter Customer ID: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Customer ID must be a number.");
            scanner.nextLine();
            return;
        }
        int customerId = scanner.nextInt();
        scanner.nextLine();

        Customer customer = customerService.getCustomer(customerId);
        if (customer == null) {
            System.out.println("Customer not found with ID: " + customerId);
            return;
        }
        
        List<ProductQuantityPair> itemsForOrder = new ArrayList<>();
        int productId;
        do {
            System.out.print("Enter Product ID to add to order (or -1 to complete): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Product ID must be a number.");
                scanner.nextLine();
                productId = 0; // Ensures loop continues if input is invalid
                continue;
            }
            productId = scanner.nextInt();
            scanner.nextLine();

            if (productId != -1) {
                Product product = productService.getProductById(productId);
                if (product == null) {
                    System.out.println("Product not found with ID: " + productId);
                    continue;
                }

                System.out.print("Enter quantity: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Quantity must be a number.");
                    scanner.nextLine();
                    continue;
                }
                int quantity = scanner.nextInt();
                scanner.nextLine();

                if (quantity > 0) {
                    itemsForOrder.add(new ProductQuantityPair(product, quantity));
                } else {
                    System.out.println("Quantity must be positive.");
                }
            }
        } while (productId != -1);

        if (!itemsForOrder.isEmpty()) {
            Order order = new Order(customer, itemsForOrder);
            orderService.placeOrder(order);
            customer.addOrder(order); // Link the order to the customer
            System.out.println("Order placed successfully! Order ID: " + order.getOrderId());
        } else {
            System.out.println("No items added to the order. Order not placed.");
        }
    }
    
    private static void viewCustomerOrders(Scanner scanner) {
        System.out.print("Enter Customer ID: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Customer ID must be a number.");
            scanner.nextLine();
            return;
        }
        int customerId = scanner.nextInt();
        scanner.nextLine();

        Customer customer = customerService.getCustomer(customerId);
        if (customer == null) {
            System.out.println("Customer not found with ID: " + customerId);
            return;
        }
        
        System.out.println("\n--- Orders for Customer ID: " + customerId + " (" + customer.getUsername() + ") ---");
        List<Order> orders = customer.getOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders found for this customer.");
        } else {
            for (Order order : orders) {
                System.out.println("Order ID: " + order.getOrderId() + ", Status: " + order.getStatus());
                for (ProductQuantityPair pair : order.getProducts()) {
                    System.out.println("Product: " + pair.getProduct().getName() + ", Quantity: " + pair.getQuantity());
                }
                System.out.println("-------------------------");
            }
        }
    }
}