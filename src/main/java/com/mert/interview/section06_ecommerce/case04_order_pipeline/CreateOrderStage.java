package com.mert.interview.section06_ecommerce.case04_order_pipeline;

public class CreateOrderStage implements OrderStage {

    public static final String STATUS_CREATED = "CREATED";

    @Override
    public OrderContext execute(OrderContext context) {
        return context.withStatus(STATUS_CREATED);
    }
}
