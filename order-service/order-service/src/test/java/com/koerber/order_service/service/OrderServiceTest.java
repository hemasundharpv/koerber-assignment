package com.koerber.order_service.service;

import com.koerber.order_service.client.InventoryClient;
import com.koerber.order_service.dto.OrderRequest;
import com.koerber.order_service.entity.Order;
import com.koerber.order_service.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @Mock
    private InventoryClient inventoryClient;

    @InjectMocks
    private OrderService service;

    @Test
    void shouldPlaceOrder() {

        OrderRequest request = new OrderRequest();
        request.setProductId(1004L);
        request.setQuantity(5);

        service.placeOrder(request);


        verify(inventoryClient).updateInventory(request);


        verify(repository).save(any(Order.class));
    }
}