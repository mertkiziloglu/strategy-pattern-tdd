package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CalculateTaxStageTest {

    @Test
    @DisplayName("%20 KDV discountedTotal uzerinden hesaplanir")
    void calculatesTwentyPercentTax() {
        OrderContext ctx = new OrderContext(
                "order-1",
                List.of(new CartItem("p-1", new BigDecimal("100.00"))),
                new BigDecimal("100.00")
        ).withShippingFee(new BigDecimal("15.00"));
        CalculateTaxStage stage = new CalculateTaxStage();

        OrderContext output = stage.execute(ctx);

        assertThat(output.tax()).isEqualByComparingTo("20.00");
    }

    @Test
    @DisplayName("grandTotal = discountedTotal + shipping + tax")
    void computesGrandTotal() {
        OrderContext ctx = new OrderContext(
                "order-1",
                List.of(new CartItem("p-1", new BigDecimal("100.00"))),
                new BigDecimal("100.00")
        ).withShippingFee(new BigDecimal("15.00"));
        CalculateTaxStage stage = new CalculateTaxStage();

        OrderContext output = stage.execute(ctx);

        assertThat(output.grandTotal()).isEqualByComparingTo("135.00");
    }
}
