package com.mert.interview.section06_ecommerce.case01_shopping_cart_discount;

import java.math.BigDecimal;
import java.util.List;

public class PercentageDiscountRule implements DiscountRule {

    private final BigDecimal percent;

    public PercentageDiscountRule(BigDecimal percent) {
        this.percent = percent;
    }

    @Override
    public BigDecimal apply(BigDecimal subtotal, List<CartItem> items) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
