package com.mert.interview.section07_test_writing.case03_rest_controller_mockmvc;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String productId) {
        super("Urun bulunamadi: " + productId);
    }
}
