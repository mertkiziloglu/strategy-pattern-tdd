package com.mert.interview.section05_streams.case02_product_catalog_filter;

import java.math.BigDecimal;

public record ProductFilterCriteria(
        String category,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        Integer minStock,
        Double minRating,
        SortBy sortBy) {
}
