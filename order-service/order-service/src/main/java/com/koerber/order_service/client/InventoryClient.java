package com.koerber.order_service.client;

import com.koerber.order_service.dto.OrderRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class InventoryClient {

    private final RestTemplate restTemplate;

    private static final String INVENTORY_URL =
            "http://localhost:8081/inventory/update";

    public String updateInventory(OrderRequest request) {

        return restTemplate.postForObject(
                INVENTORY_URL,
                request,
                String.class
        );
    }
}