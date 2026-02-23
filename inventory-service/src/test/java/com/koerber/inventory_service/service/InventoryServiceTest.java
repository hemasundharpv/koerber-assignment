package com.koerber.inventory_service.service;

import com.koerber.inventory_service.entity.InventoryBatch;
import com.koerber.inventory_service.factory.InventoryUpdateStrategy;
import com.koerber.inventory_service.factory.InventoryUpdateStrategyFactory;
import com.koerber.inventory_service.repository.InventoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private InventoryRepository repository;

    @Mock
    private InventoryUpdateStrategyFactory factory;

    @Mock
    private InventoryUpdateStrategy strategy;

    @InjectMocks
    private InventoryService service;

    @Test
    void shouldReduceStock() {

        InventoryBatch batch = new InventoryBatch();
        batch.setBatchId(1L);
        batch.setProductId(1004L);
        batch.setProductName("Headphones");
        batch.setQuantity(10);
        batch.setExpiryDate(LocalDate.now());

        List<InventoryBatch> batches = List.of(batch);

        when(repository.findByProductIdOrderByExpiryDateAsc(1004L))
                .thenReturn(batches);

        when(factory.getStrategy()).thenReturn(strategy);

        service.updateInventory(1004L, 5);

        verify(strategy).updateInventory(batches, 5);
        verify(repository).saveAll(batches);


    }
}