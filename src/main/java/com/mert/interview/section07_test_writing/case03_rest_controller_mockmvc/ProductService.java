package com.mert.interview.section07_test_writing.case03_rest_controller_mockmvc;

import java.util.List;

public interface ProductService {

    ProductDto findById(String id);

    ProductDto create(CreateProductRequest request);

    List<ProductDto> findAll(String category);
}
