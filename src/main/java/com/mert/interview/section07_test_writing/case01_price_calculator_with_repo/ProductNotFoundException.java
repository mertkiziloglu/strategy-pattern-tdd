package com.mert.interview.section07_test_writing.case01_price_calculator_with_repo;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String productId) {
        super("Urun bulunamadi: " + productId);
    }
}
