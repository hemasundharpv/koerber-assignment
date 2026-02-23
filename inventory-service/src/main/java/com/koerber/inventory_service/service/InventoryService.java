package com.koerber.inventory_service.service;

import com.koerber.inventory_service.entity.InventoryBatch;
import com.koerber.inventory_service.factory.InventoryUpdateStrategyFactory;
import com.koerber.inventory_service.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository repository;
    private final InventoryUpdateStrategyFactory factory;


    public List<InventoryBatch> getInventory(Long productId) {
        return repository
                .findByProductIdOrderByExpiryDateAsc(productId);
    }

    public void updateInventory(Long productId, int quantity) {

        List<InventoryBatch> batches =
                repository.findByProductIdOrderByExpiryDateAsc(productId);

        factory.getStrategy().updateInventory(batches, quantity);

        repository.saveAll(batches);
    }
}