package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import java.util.Map;

public class ReserveStockStage implements OrderStage {

    private final Map<String, Integer> availableStock;

    public ReserveStockStage(Map<String, Integer> availableStock) {
        this.availableStock = availableStock;
    }

    @Override
    public OrderContext execute(OrderContext context) {
        for (CartItem item : context.cart()) {
            int available = availableStock.getOrDefault(item.productId(), 0);
            if (available < item.quantity()) {
                throw new OutOfStockException(item.productId());
            }
        }
        return context.withStockReserved(true);
    }
}
