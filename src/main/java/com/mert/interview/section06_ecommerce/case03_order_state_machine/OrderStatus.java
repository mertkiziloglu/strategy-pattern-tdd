package com.mert.interview.section06_ecommerce.case03_order_state_machine;

public enum OrderStatus {
    CREATED,
    PAID,
    PREPARING,
    SHIPPED,
    DELIVERED,
    CANCELLED,
    RETURNED
}
