package com.mert.interview.section06_ecommerce.case04_order_pipeline;

public class OutOfStockException extends RuntimeException {
    public OutOfStockException(String productId) {
        super("Yetersiz stok: " + productId);
    }
}
