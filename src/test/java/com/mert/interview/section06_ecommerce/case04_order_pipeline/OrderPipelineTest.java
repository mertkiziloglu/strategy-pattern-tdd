package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderPipelineTest {

    @Test
    @DisplayName("Bos stage listesi context'i degistirmeden geri doner")
    void emptyPipelineReturnsContextUnchanged() {
        OrderContext input = new OrderContext("order-1");
        OrderPipeline pipeline = new OrderPipeline(List.of());

        OrderContext output = pipeline.execute(input);

        assertThat(output).isEqualTo(input);
    }

    @Test
    @DisplayName("Tek stage calistiginda context'e uygulanir")
    void singleStageIsApplied() {
        OrderStage toUpper = ctx -> new OrderContext(ctx.orderId().toUpperCase());
        OrderPipeline pipeline = new OrderPipeline(List.of(toUpper));

        OrderContext output = pipeline.execute(new OrderContext("order-1"));

        assertThat(output.orderId()).isEqualTo("ORDER-1");
    }

    @Test
    @DisplayName("Iki stage sirayla calisir — ilkinin ciktisi ikincinin girdisi olur")
    void twoStagesRunInOrder() {
        OrderStage appendA = ctx -> new OrderContext(ctx.orderId() + "-A");
        OrderStage appendB = ctx -> new OrderContext(ctx.orderId() + "-B");
        OrderPipeline pipeline = new OrderPipeline(List.of(appendA, appendB));

        OrderContext output = pipeline.execute(new OrderContext("x"));

        assertThat(output.orderId()).isEqualTo("x-A-B");
    }

    @Test
    @DisplayName("Bir stage exception firlatirsa sonraki stage'ler calismaz")
    void failFastOnException() {
        AtomicBoolean secondRan = new AtomicBoolean(false);
        OrderStage throwing = ctx -> {
            throw new EmptyCartException();
        };
        OrderStage shouldNotRun = ctx -> {
            secondRan.set(true);
            return ctx;
        };
        OrderPipeline pipeline = new OrderPipeline(List.of(throwing, shouldNotRun));

        assertThatThrownBy(() -> pipeline.execute(new OrderContext("order-1")))
                .isInstanceOf(EmptyCartException.class);
        assertThat(secondRan).isFalse();
    }

    @Test
    @DisplayName("Tam pipeline: 6 stage sirayla calisir ve siparis olusturur")
    void fullPipelineEndToEnd() {
        OrderContext input = new OrderContext(
                "order-1",
                List.of(
                        new CartItem("p-1", new BigDecimal("100.00"), 2),
                        new CartItem("p-2", new BigDecimal("50.00"), 1)
                )
        );
        OrderPipeline pipeline = new OrderPipeline(List.of(
                new ValidateCartStage(),
                new ApplyDiscountStage(new BigDecimal("10")),
                new CalculateShippingStage(),
                new CalculateTaxStage(),
                new ReserveStockStage(Map.of("p-1", 10, "p-2", 10)),
                new CreateOrderStage()
        ));

        OrderContext output = pipeline.execute(input);

        assertThat(output.discountedTotal()).isEqualByComparingTo("225.00");
        assertThat(output.shippingFee()).isEqualByComparingTo("0");
        assertThat(output.tax()).isEqualByComparingTo("45.00");
        assertThat(output.grandTotal()).isEqualByComparingTo("270.00");
        assertThat(output.stockReserved()).isTrue();
        assertThat(output.status()).isEqualTo("CREATED");
    }
}
