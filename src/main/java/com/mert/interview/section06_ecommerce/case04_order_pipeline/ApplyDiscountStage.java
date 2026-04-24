package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ApplyDiscountStage implements OrderStage {

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    private final BigDecimal percentage;

    public ApplyDiscountStage(BigDecimal percentage) {
        this.percentage = percentage;
    }

    @Override
    public OrderContext execute(OrderContext context) {
        BigDecimal subtotal = context.cart().stream()
                .map(item -> item.price().multiply(BigDecimal.valueOf(item.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal discount = subtotal.multiply(percentage)
                .divide(HUNDRED, 2, RoundingMode.HALF_UP);
        return context.withDiscountedTotal(subtotal.subtract(discount));
    }
}
