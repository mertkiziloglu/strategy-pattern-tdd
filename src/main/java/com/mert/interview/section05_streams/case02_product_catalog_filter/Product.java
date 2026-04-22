package com.mert.interview.section05_streams.case02_product_catalog_filter;

import java.math.BigDecimal;

public record Product(String id, String name, String category, BigDecimal price, int stock, double rating) {
}
