package com.mert.interview.section06_ecommerce.case01_shopping_cart_discount;

import java.math.BigDecimal;
import java.util.List;

public class CouponDiscountRule implements DiscountRule {

    private final String code;
    private final BigDecimal flatAmount;

    public CouponDiscountRule(String code, BigDecimal flatAmount) {
        this.code = code;
        this.flatAmount = flatAmount;
    }

    public String getCode() {
        return code;
    }

    @Override
    public BigDecimal apply(BigDecimal subtotal, List<CartItem> items) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
