package com.telusko.SpringEcom.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.SpringEcom.model.Order;
import com.telusko.SpringEcom.model.OrderItem;
import com.telusko.SpringEcom.model.Product;
import com.telusko.SpringEcom.model.dto.OrderItemRequest;
import com.telusko.SpringEcom.model.dto.OrderItemResponse;
import com.telusko.SpringEcom.model.dto.OrderRequest;
import com.telusko.SpringEcom.model.dto.OrderResponse;
import com.telusko.SpringEcom.repository.OrderRepo;
import com.telusko.SpringEcom.repository.ProductRepository;

@Service
public class OrderService {

    @Autowired
    private ProductRepository productRepo;
    @Autowired
    private OrderRepo orderRepo;

    public OrderResponse placeOrder(OrderRequest orderRequest) {
        System.out.println("=== Starting order placement ===");
        System.out.println("Customer: " + orderRequest.customerName());
        System.out.println("Email: " + orderRequest.email());
        System.out.println("Items count: " + orderRequest.items().size());
        
        // Create and save the order first (without order items)
        Order order = new Order();
        String orderId = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);
        order.setCustomerName(orderRequest.customerName());
        order.setEmail(orderRequest.email());
        order.setStatus("PLACED");
        order.setOrderDate(java.time.LocalDate.now());
        
        System.out.println("Order object created with ID: " + orderId);
        
        // Create order items
        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderItemRequest itemReq : orderRequest.items()) {
            System.out.println("Processing item - ProductID: " + itemReq.productId() + ", Quantity: " + itemReq.quantity());
            
            Product product = productRepo.findById(itemReq.productId())
            .orElseThrow(() -> new RuntimeException("Product not found with ID: " + itemReq.productId()));
            
            System.out.println("Found product: " + product.getName() + ", Stock: " + product.getStockQuantity());
            
            // Update product stock
            product.setStockQuantity(product.getStockQuantity() - itemReq.quantity());
            productRepo.save(product);
            
            System.out.println("Updated stock to: " + product.getStockQuantity());

            // Create order item without setting order reference yet
            OrderItem orderItem = OrderItem.builder()
            .product(product)
            .quantity(itemReq.quantity())
            .totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity())))
            .build();
            orderItems.add(orderItem);
            
            System.out.println("OrderItem created");
        }

        System.out.println("All order items created. Count: " + orderItems.size());
        
        // Set order items to order and save (cascade will save order items)
        order.setOrderItems(orderItems);
        
        // Set bidirectional relationship
        for (OrderItem item : orderItems) {
            item.setOrder(order);
        }
        
        System.out.println("About to save order to database...");
        Order savedOrder = orderRepo.save(order);
        System.out.println("Order saved successfully with ID: " + savedOrder.getId());

        List<OrderItemResponse> itemResponses = new ArrayList<>();
        for (OrderItem oi : orderItems) {
            OrderItemResponse itemResponse = new OrderItemResponse(
                oi.getProduct().getName(),
                oi.getQuantity(),
                oi.getTotalPrice()
            );
            itemResponses.add(itemResponse);
        }

        OrderResponse orderResponse = new OrderResponse(
            savedOrder.getOrderId(),
            savedOrder.getCustomerName(),
            savedOrder.getEmail(),
            savedOrder.getStatus(),
            savedOrder.getOrderDate(),
            itemResponses
        );
        return orderResponse;
    }

    public List<OrderResponse> getAllOrderResponses() {
        // Implementation for fetching all orders
        List<Order> orders = orderRepo.findAll();
        List<OrderResponse> orderResponses = new ArrayList<>();
        for (Order order : orders) {
            List<OrderItemResponse> itemResponses = new ArrayList<>();
            for (OrderItem oi : order.getOrderItems()) {
                OrderItemResponse itemResponse = new OrderItemResponse(
                    oi.getProduct().getName(),
                    oi.getQuantity(),
                    oi.getTotalPrice()
                );
                itemResponses.add(itemResponse);
            }
            OrderResponse orderResponse = new OrderResponse(
                order.getOrderId(),
                order.getCustomerName(),
                order.getEmail(),
                order.getStatus(),
                order.getOrderDate(),
                itemResponses
            );
            orderResponses.add(orderResponse);
        }
        return orderResponses;
    }
}