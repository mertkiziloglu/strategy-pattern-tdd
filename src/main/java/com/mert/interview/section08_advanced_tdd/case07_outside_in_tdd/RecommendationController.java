package com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RecommendationController {

    private final RecommendationService service;

    public RecommendationController(RecommendationService service) {
        this.service = service;
    }

    @GetMapping("/products/{id}/recommendations")
    public List<Product> recommendations(@PathVariable("id") String id) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
