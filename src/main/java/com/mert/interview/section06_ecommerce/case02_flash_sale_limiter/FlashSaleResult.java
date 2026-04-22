package com.mert.interview.section06_ecommerce.case02_flash_sale_limiter;

public sealed interface FlashSaleResult
        permits FlashSaleResult.Success,
                FlashSaleResult.NotStarted,
                FlashSaleResult.Ended,
                FlashSaleResult.OutOfStock,
                FlashSaleResult.PerUserLimitExceeded {

    record Success(String userId, int quantity, int remainingStock) implements FlashSaleResult {}

    record NotStarted() implements FlashSaleResult {}

    record Ended() implements FlashSaleResult {}

    record OutOfStock() implements FlashSaleResult {}

    record PerUserLimitExceeded() implements FlashSaleResult {}
}
