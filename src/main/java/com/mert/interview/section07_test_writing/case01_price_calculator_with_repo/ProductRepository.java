package com.mert.interview.section07_test_writing.case01_price_calculator_with_repo;

import java.util.List;

public interface ProductRepository {

    Product findById(String id);

    List<Product> findAllByIds(List<String> ids);
}
