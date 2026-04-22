package com.mert.interview.section05_streams.case01_order_analytics;

import java.math.BigDecimal;

public record Order(String orderId, String customerId, String category, BigDecimal amount, OrderStatus status) {
}
