package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculateTaxStage implements OrderStage {

    private static final BigDecimal TAX_RATE = new BigDecimal("0.20");

    @Override
    public OrderContext execute(OrderContext context) {
        BigDecimal tax = context.discountedTotal()
                .multiply(TAX_RATE)
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal shipping = context.shippingFee() == null ? BigDecimal.ZERO : context.shippingFee();
        BigDecimal grandTotal = context.discountedTotal().add(shipping).add(tax);
        return context.withTax(tax).withGrandTotal(grandTotal);
    }
}
