package com.mert.interview.section07_test_writing.case01_price_calculator_with_repo;

import java.math.BigDecimal;

public record Product(String id, String name, BigDecimal price, boolean inStock) {
}
