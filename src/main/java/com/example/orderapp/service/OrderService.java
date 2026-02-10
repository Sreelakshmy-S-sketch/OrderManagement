package com.example.orderapp.service;

import com.example.orderapp.dao.OrderDAO;
import com.example.orderapp.model.Order;

import java.util.List;

public class OrderService {
    private final OrderDAO dao;

    public OrderService() throws Exception {
        this.dao = new OrderDAO();
    }

    public int placeOrder(Order order) throws Exception {
        validate(order);
        return dao.save(order);
    }

    public Order getOrder(int id) throws Exception {
        return dao.findById(id);
    }

    public List<Order> listOrders() throws Exception {
        return dao.findAll();
    }

    private void validate(Order order) {
        if (order.getProductName() == null || order.getProductName().trim().isEmpty())
            throw new IllegalArgumentException("productName is required");
        if (order.getQuantity() <= 0) throw new IllegalArgumentException("quantity must be > 0");
        if (order.getPrice() == null || order.getPrice().signum() <= 0) throw new IllegalArgumentException("price must be > 0");
    }
}
