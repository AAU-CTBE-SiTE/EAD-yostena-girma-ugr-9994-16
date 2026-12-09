package com.urica.aiservice;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OrderDataClient {

    private final RestClient restClient;

    public OrderDataClient(RestClient.Builder loadBalancedRestClientBuilder) {
        this.restClient = loadBalancedRestClientBuilder.baseUrl("http://order-service").build();
    }

    public List<String> whoOrdersWhat() {
        String[] lines = restClient.get()
                .uri("/orders/who")
                .retrieve()
                .body(String[].class);
        return lines == null ? List.of() : Arrays.asList(lines);
    }

}
