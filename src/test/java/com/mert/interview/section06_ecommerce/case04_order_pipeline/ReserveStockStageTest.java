package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReserveStockStageTest {

    @Test
    @DisplayName("Stok yeterli ise stockReserved true olur")
    void reservesWhenStockSufficient() {
        OrderContext ctx = new OrderContext(
                "order-1",
                List.of(new CartItem("p-1", new BigDecimal("10.00"), 2))
        );
        ReserveStockStage stage = new ReserveStockStage(Map.of("p-1", 5));

        OrderContext output = stage.execute(ctx);

        assertThat(output.stockReserved()).isTrue();
    }

    @Test
    @DisplayName("Stok yetersiz ise OutOfStockException firlatir")
    void throwsWhenStockInsufficient() {
        OrderContext ctx = new OrderContext(
                "order-1",
                List.of(new CartItem("p-1", new BigDecimal("10.00"), 3))
        );
        ReserveStockStage stage = new ReserveStockStage(Map.of("p-1", 2));

        assertThatThrownBy(() -> stage.execute(ctx))
                .isInstanceOf(OutOfStockException.class)
                .hasMessageContaining("p-1");
    }
}
