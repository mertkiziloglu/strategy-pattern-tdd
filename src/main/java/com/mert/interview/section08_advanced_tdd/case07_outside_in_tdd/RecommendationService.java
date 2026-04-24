package com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd;

import java.util.List;

public class RecommendationService {

    private final ProductRepository productRepository;
    private final RecommendationEngine engine;

    public RecommendationService(ProductRepository productRepository, RecommendationEngine engine) {
        this.productRepository = productRepository;
        this.engine = engine;
    }

    public List<Product> recommendFor(String productId) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
