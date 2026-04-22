package com.mert.interview.section06_ecommerce.case01_shopping_cart_discount;

import java.math.BigDecimal;
import java.util.List;

public class CompositeDiscountRule implements DiscountRule {

    private final List<DiscountRule> rules;

    public CompositeDiscountRule(List<DiscountRule> rules) {
        this.rules = rules;
    }

    @Override
    public BigDecimal apply(BigDecimal subtotal, List<CartItem> items) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
