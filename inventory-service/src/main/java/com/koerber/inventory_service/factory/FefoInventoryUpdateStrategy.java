package com.koerber.inventory_service.factory;

import com.koerber.inventory_service.entity.InventoryBatch;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FefoInventoryUpdateStrategy
        implements InventoryUpdateStrategy {

    @Override
    public void updateInventory(List<InventoryBatch> batches,
                                int quantity) {

        for (InventoryBatch batch : batches) {

            if (quantity <= 0) break;

            int available = batch.getQuantity();

            if (available >= quantity) {
                batch.setQuantity(available - quantity);
                quantity = 0;
            } else {
                batch.setQuantity(0);
                quantity -= available;
            }
        }

        if (quantity > 0) {
            throw new RuntimeException("Insufficient inventory");
        }
    }
}