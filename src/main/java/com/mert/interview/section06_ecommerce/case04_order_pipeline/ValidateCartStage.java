package com.mert.interview.section06_ecommerce.case04_order_pipeline;

public class ValidateCartStage implements OrderStage {

    @Override
    public OrderContext execute(OrderContext context) {
        if (context.cart().isEmpty()) {
            throw new EmptyCartException();
        }
        return context;
    }
}
