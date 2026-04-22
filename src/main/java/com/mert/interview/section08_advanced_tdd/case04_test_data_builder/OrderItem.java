package com.mert.interview.section08_advanced_tdd.case04_test_data_builder;

import java.math.BigDecimal;

public record OrderItem(String sku, String productName, int quantity, BigDecimal unitPrice) {
}
