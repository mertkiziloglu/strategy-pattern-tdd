package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CalculateShippingStageTest {

    @Test
    @DisplayName("150 TL altindaki sepete 15 TL kargo ucreti eklenir")
    void addsShippingFeeBelowThreshold() {
        OrderContext ctx = new OrderContext(
                "order-1",
                List.of(new CartItem("p-1", new BigDecimal("100.00"))),
                new BigDecimal("100.00")
        );
        CalculateShippingStage stage = new CalculateShippingStage();

        OrderContext output = stage.execute(ctx);

        assertThat(output.shippingFee()).isEqualByComparingTo("15.00");
    }

    @Test
    @DisplayName("150 TL ve ustundeki sepette kargo ucretsizdir")
    void freeShippingAtOrAboveThreshold() {
        OrderContext ctx = new OrderContext(
                "order-1",
                List.of(new CartItem("p-1", new BigDecimal("200.00"))),
                new BigDecimal("200.00")
        );
        CalculateShippingStage stage = new CalculateShippingStage();

        OrderContext output = stage.execute(ctx);

        assertThat(output.shippingFee()).isEqualByComparingTo("0");
    }

    @Test
    @DisplayName("Sinir tam 150 TL: kargo ucretsiz")
    void freeShippingExactlyAtThreshold() {
        OrderContext ctx = new OrderContext(
                "order-1",
                List.of(new CartItem("p-1", new BigDecimal("150.00"))),
                new BigDecimal("150.00")
        );
        CalculateShippingStage stage = new CalculateShippingStage();

        OrderContext output = stage.execute(ctx);

        assertThat(output.shippingFee()).isEqualByComparingTo("0");
    }
}
