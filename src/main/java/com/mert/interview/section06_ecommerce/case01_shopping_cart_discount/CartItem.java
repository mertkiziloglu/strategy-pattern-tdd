package com.mert.interview.section06_ecommerce.case01_shopping_cart_discount;

import java.math.BigDecimal;

public record CartItem(String productId, String productName, int quantity, BigDecimal unitPrice) {
}
