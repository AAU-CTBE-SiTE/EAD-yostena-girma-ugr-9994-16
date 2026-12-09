package com.urica.apiservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.cloud.config.enabled=false",
        "spring.cloud.config.import-check.enabled=false",
        "eureka.client.enabled=false",
        "spring.cloud.gateway.server.webflux.routes[0].id=order-service",
        "spring.cloud.gateway.server.webflux.routes[0].uri=http://localhost:8081",
        "spring.cloud.gateway.server.webflux.routes[0].predicates[0]=Path=/orders/**",
        "spring.cloud.gateway.server.webflux.routes[1].id=ai-service",
        "spring.cloud.gateway.server.webflux.routes[1].uri=http://localhost:8082",
        "spring.cloud.gateway.server.webflux.routes[1].predicates[0]=Path=/ai/**"
})
class ApiServiceApplicationTests {

    @Test
    void contextLoads() {
    }

}
