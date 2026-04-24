package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import java.util.List;

public class OrderPipeline {

    private final List<OrderStage> stages;

    public OrderPipeline(List<OrderStage> stages) {
        this.stages = stages;
    }

    public OrderContext execute(OrderContext context) {
        OrderContext current = context;
        for (OrderStage stage : stages) {
            current = stage.execute(current);
        }
        return current;
    }
}
