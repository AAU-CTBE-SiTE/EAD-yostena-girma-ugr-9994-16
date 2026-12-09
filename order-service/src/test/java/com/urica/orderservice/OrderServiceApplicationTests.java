package com.urica.orderservice;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.cloud.config.enabled=false",
        "spring.cloud.config.import-check.enabled=false",
        "eureka.client.enabled=false",
        "spring.datasource.url=jdbc:h2:mem:urica_orders_test;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.username=urica",
        "spring.datasource.password=urica-orders-secret",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=update",
        "spring.jpa.defer-datasource-initialization=true",
        "spring.sql.init.mode=always"
})
class OrderServiceApplicationTests {

    @Autowired
    private CustomerOrderRepository repository;

    @Autowired
    private OrderController controller;

    @Test
    void customer101HasTwoOrders() {
        assertThat(repository.countByCustomerId(101L)).isEqualTo(2L);
        assertThat(controller.count(101L).get("orderCount")).isEqualTo(2L);
    }

    @Test
    void customer102OrderedSamsung29() {
        List<String> who = controller.who();
        assertThat(who).contains("Customer 102 has ordered Samsung 29");
    }

}
