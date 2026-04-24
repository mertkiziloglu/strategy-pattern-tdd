package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CreateOrderStageTest {

    @Test
    @DisplayName("Siparisin statusunu CREATED yapar")
    void setsStatusToCreated() {
        OrderContext ctx = new OrderContext("order-1");
        CreateOrderStage stage = new CreateOrderStage();

        OrderContext output = stage.execute(ctx);

        assertThat(output.status()).isEqualTo("CREATED");
    }
}
