package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidateCartStageTest {

    @Test
    @DisplayName("Bos sepette EmptyCartException firlatir")
    void throwsWhenCartIsEmpty() {
        OrderContext ctx = new OrderContext("order-1", List.of());
        ValidateCartStage stage = new ValidateCartStage();

        assertThatThrownBy(() -> stage.execute(ctx))
                .isInstanceOf(EmptyCartException.class);
    }

    @Test
    @DisplayName("Dolu sepette context degismeden geri doner")
    void passesWhenCartIsNotEmpty() {
        OrderContext ctx = new OrderContext("order-1", List.of(new CartItem("p-1", BigDecimal.valueOf(100.0))));
        ValidateCartStage stage = new ValidateCartStage();

        OrderContext output = stage.execute(ctx);

        assertThat(output).isEqualTo(ctx);
    }
}
