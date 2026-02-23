package com.koerber.order_service.controller;

import com.koerber.order_service.dto.OrderRequest;
import com.koerber.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public String placeOrder(@RequestBody OrderRequest request) {
        return orderService.placeOrder(request);
    }
}