package com.mert.interview.section06_ecommerce.case04_order_pipeline;

@FunctionalInterface
public interface OrderStage {
    OrderContext execute(OrderContext context);
}
