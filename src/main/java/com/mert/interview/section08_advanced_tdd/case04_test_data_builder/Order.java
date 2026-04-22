package com.mert.interview.section08_advanced_tdd.case04_test_data_builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record Order(
        String id,
        Customer customer,
        List<OrderItem> items,
        BigDecimal discount,
        Instant createdAt
) {
}
