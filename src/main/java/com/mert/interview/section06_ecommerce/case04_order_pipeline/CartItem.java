package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import java.math.BigDecimal;

public record CartItem(String productId, BigDecimal price, int quantity) {

    public CartItem(String productId, BigDecimal price) {
        this(productId, price, 1);
    }
}
