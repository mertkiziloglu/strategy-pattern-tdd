package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import java.math.BigDecimal;

public class CalculateShippingStage implements OrderStage {

    private static final BigDecimal FREE_SHIPPING_THRESHOLD = new BigDecimal("150");
    private static final BigDecimal SHIPPING_FEE = new BigDecimal("15.00");

    @Override
    public OrderContext execute(OrderContext context) {
        BigDecimal fee = context.discountedTotal().compareTo(FREE_SHIPPING_THRESHOLD) < 0
                ? SHIPPING_FEE
                : BigDecimal.ZERO;
        return context.withShippingFee(fee);
    }
}
