package com.craft.OrderService.service;

import com.craft.OrderService.model.Orders;
import com.craft.OrderService.repo.OrderRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepo orderRepo;

    public OrderService(OrderRepo orderRepo) {
        this.orderRepo = orderRepo;
    }

    public List<Orders> getAllOrders() {
        return orderRepo.findAll();
    }

    public List<Orders> getOrdersByCustomerId(String customerId) {
        return orderRepo.findByCustomerId(customerId);
    }

    public Orders saveOrder(Orders orders) {   //called by the controller
        return orderRepo.save(orders);
    }

    public void deleteOrder(String id) {
        orderRepo.deleteById(id);
    }

    public Optional<Orders> getOrderById(String id) {
        return orderRepo.findById(id);
    }
}
