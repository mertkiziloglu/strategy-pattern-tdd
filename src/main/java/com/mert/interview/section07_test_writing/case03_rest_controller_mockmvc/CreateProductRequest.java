package com.mert.interview.section07_test_writing.case03_rest_controller_mockmvc;

import java.math.BigDecimal;

public record CreateProductRequest(String name, BigDecimal price, String category) {
}
