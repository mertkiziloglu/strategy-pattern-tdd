package com.mert.interview.section07_test_writing.case01_price_calculator_with_repo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class PriceCalculator {

    private final ProductRepository productRepository;

    public PriceCalculator(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public BigDecimal calculateBasketTotal(Map<String, Integer> productIdToQuantity) {
        if (productIdToQuantity == null || productIdToQuantity.isEmpty()) {
            return BigDecimal.ZERO;
        }

        List<String> ids = List.copyOf(productIdToQuantity.keySet());
        List<Product> products = productRepository.findAllByIds(ids);

        Map<String, Product> byId = products.stream()
                .collect(java.util.stream.Collectors.toMap(Product::id, p -> p));

        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<String, Integer> entry : productIdToQuantity.entrySet()) {
            String id = entry.getKey();
            Integer quantity = entry.getValue();
            Product product = byId.get(id);
            if (product == null) {
                throw new ProductNotFoundException(id);
            }
            if (!product.inStock()) {
                throw new OutOfStockException(id);
            }
            BigDecimal line = product.price().multiply(BigDecimal.valueOf(quantity));
            total = total.add(line);
        }
        return total;
    }
}
