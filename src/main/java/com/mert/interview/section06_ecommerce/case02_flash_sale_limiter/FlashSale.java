package com.mert.interview.section06_ecommerce.case02_flash_sale_limiter;

import java.time.Clock;
import java.time.Instant;

public class FlashSale {

    private final String productId;
    private final int totalStock;
    private final int perUserLimit;
    private final Instant startAt;
    private final Instant endAt;
    private final Clock clock;

    public FlashSale(String productId, int totalStock, int perUserLimit, Instant startAt, Instant endAt, Clock clock) {
        this.productId = productId;
        this.totalStock = totalStock;
        this.perUserLimit = perUserLimit;
        this.startAt = startAt;
        this.endAt = endAt;
        this.clock = clock;
    }

    public FlashSaleResult tryPurchase(String userId, int quantity) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public String getProductId() {
        return productId;
    }
}
