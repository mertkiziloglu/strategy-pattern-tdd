package com.mert.interview.section06_ecommerce.case01_shopping_cart_discount;

import java.math.BigDecimal;
import java.util.List;

public interface DiscountRule {

    BigDecimal apply(BigDecimal subtotal, List<CartItem> items);
}
