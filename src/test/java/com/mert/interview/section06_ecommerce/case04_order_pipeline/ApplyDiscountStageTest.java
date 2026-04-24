package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ApplyDiscountStageTest {

    @Test
    @DisplayName("%10 kupon ile subtotal'dan indirim uygular")
    void applies10PercentDiscount() {
        OrderContext ctx = new OrderContext(
                "order-1",
                List.of(new CartItem("p-1", new BigDecimal("100.00")))
        );
        ApplyDiscountStage stage = new ApplyDiscountStage(new BigDecimal("10"));

        OrderContext output = stage.execute(ctx);

        assertThat(output.discountedTotal()).isEqualByComparingTo("90.00");
    }

}
