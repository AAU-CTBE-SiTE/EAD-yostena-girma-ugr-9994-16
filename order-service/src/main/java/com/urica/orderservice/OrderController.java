package com.urica.orderservice;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final CustomerOrderRepository repository;

    public OrderController(CustomerOrderRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<CustomerOrder> all() {
        return repository.findAll();
    }

    @GetMapping("/count")
    public Map<String, Object> count(@RequestParam Long customerId) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("customerId", customerId);
        response.put("orderCount", repository.countByCustomerId(customerId));
        return response;
    }

    @GetMapping("/who")
    public List<String> who() {
        return repository.findAll().stream()
                .map(order -> "Customer " + order.getCustomerId() + " has ordered " + order.getProduct())
                .toList();
    }

}
