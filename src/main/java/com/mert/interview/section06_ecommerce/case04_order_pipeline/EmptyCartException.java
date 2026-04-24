package com.mert.interview.section06_ecommerce.case04_order_pipeline;

public class EmptyCartException extends RuntimeException {
    public EmptyCartException() {
        super("Sepet bos olamaz");
    }
}
