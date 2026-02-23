package com.koerber.order_service.service;

import com.koerber.order_service.client.InventoryClient;
import com.koerber.order_service.dto.OrderRequest;
import com.koerber.order_service.entity.Order;
import com.koerber.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final InventoryClient inventoryClient;
    private final OrderRepository orderRepository;

    public String placeOrder(OrderRequest request) {


        String response = inventoryClient.updateInventory(request);


        Order order = new Order();
        order.setOrderId(System.currentTimeMillis());
        order.setProductId(request.getProductId());
        order.setProductName("Product");
        order.setQuantity(request.getQuantity());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());


        orderRepository.save(order);

        return "Order placed successfully → " + response;
    }
}