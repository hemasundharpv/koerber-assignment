package com.koerber.inventory_service.controller;

import com.koerber.inventory_service.dto.InventoryUpdateRequest;
import com.koerber.inventory_service.entity.InventoryBatch;
import com.koerber.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @GetMapping("/{productId}")
    public List<InventoryBatch> getInventory(@PathVariable Long productId) {

        return service.getInventory(productId);
    }

    @PostMapping("/update")
    public String updateInventory(@RequestBody InventoryUpdateRequest request) {
        service.updateInventory(request.getProductId(), request.getQuantity());
        return "Inventory updated successfully";
    }
}