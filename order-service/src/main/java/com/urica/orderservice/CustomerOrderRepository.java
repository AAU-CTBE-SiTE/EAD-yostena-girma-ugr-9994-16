package com.urica.orderservice;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {

    long countByCustomerId(Long customerId);

    List<CustomerOrder> findByCustomerId(Long customerId);

}
