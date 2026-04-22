package com.mert.interview.section06_ecommerce.case01_shopping_cart_discount;

import java.math.BigDecimal;
import java.util.List;

public class FreeShippingRule implements DiscountRule {

    public static final BigDecimal SHIPPING_FEE = new BigDecimal("15.00");

    private final BigDecimal threshold;

    public FreeShippingRule(BigDecimal threshold) {
        this.threshold = threshold;
    }

    @Override
    public BigDecimal apply(BigDecimal subtotal, List<CartItem> items) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
