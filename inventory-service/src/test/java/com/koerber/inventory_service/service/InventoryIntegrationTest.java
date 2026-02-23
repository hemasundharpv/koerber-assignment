package com.koerber.inventory_service.service;

import com.koerber.inventory_service.entity.InventoryBatch;
import com.koerber.inventory_service.repository.InventoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class InventoryIntegrationTest {

    @Autowired
    private InventoryService service;

    @Autowired
    private InventoryRepository repository;

    @Test
    void shouldUpdateInventoryInDatabase() {

        service.updateInventory(1004L, 5);

        List<InventoryBatch> batches =
                repository.findByProductIdOrderByExpiryDateAsc(1004L);

        int totalQuantity = batches.stream()
                .mapToInt(InventoryBatch::getQuantity)
                .sum();

        assertTrue(totalQuantity < 76);
    }
}