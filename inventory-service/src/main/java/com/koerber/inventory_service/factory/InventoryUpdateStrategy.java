package com.koerber.inventory_service.factory;

import com.koerber.inventory_service.entity.InventoryBatch;

import java.util.List;

public interface InventoryUpdateStrategy {

    void updateInventory(List<InventoryBatch> batches, int quantity);
}