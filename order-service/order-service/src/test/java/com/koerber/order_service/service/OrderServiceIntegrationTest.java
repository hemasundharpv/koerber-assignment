package com.koerber.order_service.service;

import com.koerber.order_service.client.InventoryClient;
import com.koerber.order_service.dto.OrderRequest;
import com.koerber.order_service.entity.Order;
import com.koerber.order_service.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;


import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

@SpringBootTest
class OrderServiceIntegrationTest {

    @Autowired
    private OrderService service;

    @Autowired
    private OrderRepository repository;

    @MockitoBean
    private InventoryClient inventoryClient;

    @Test
    void shouldSaveOrderInDatabase() {
        repository.deleteAll();

        OrderRequest request = new OrderRequest();
        request.setProductId(1004L);
        request.setQuantity(3);

        service.placeOrder(request);

        List<Order> orders = repository.findAll();

        assertEquals(1, orders.size());
        assertEquals(1004L, orders.get(0).getProductId());

        verify(inventoryClient).updateInventory(request);
    }
}