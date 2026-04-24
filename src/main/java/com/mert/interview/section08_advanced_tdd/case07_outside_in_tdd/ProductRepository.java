package com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findById(String id);
    List<Product> findByCategory(String category);
}
