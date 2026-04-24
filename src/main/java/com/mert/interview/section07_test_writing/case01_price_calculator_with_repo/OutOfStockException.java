package com.mert.interview.section07_test_writing.case01_price_calculator_with_repo;

public class OutOfStockException extends RuntimeException {

    public OutOfStockException(String productId) {
        super("Urun stokta degil: " + productId);
    }
}
