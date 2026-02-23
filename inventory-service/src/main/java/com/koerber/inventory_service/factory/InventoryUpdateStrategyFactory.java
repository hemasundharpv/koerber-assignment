package com.koerber.inventory_service.factory;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryUpdateStrategyFactory {

    private final FefoInventoryUpdateStrategy fefoStrategy;

    public InventoryUpdateStrategy getStrategy() {
        return fefoStrategy;
    }
}