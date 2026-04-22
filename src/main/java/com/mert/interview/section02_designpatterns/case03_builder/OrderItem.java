package com.mert.interview.section02_designpatterns.case03_builder;

import java.math.BigDecimal;

public record OrderItem(String productId, int quantity, BigDecimal unitPrice) {
}
