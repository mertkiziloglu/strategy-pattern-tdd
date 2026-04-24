package com.mert.interview.section06_ecommerce.case04_order_pipeline;

import java.math.BigDecimal;
import java.util.List;

public record OrderContext(
        String orderId,
        List<CartItem> cart,
        BigDecimal discountedTotal,
        BigDecimal shippingFee,
        BigDecimal tax,
        BigDecimal grandTotal,
        boolean stockReserved,
        String status
) {

    public OrderContext(String orderId) {
        this(orderId, List.of(), null, null, null, null, false, null);
    }

    public OrderContext(String orderId, List<CartItem> cart) {
        this(orderId, cart, null, null, null, null, false, null);
    }

    public OrderContext(String orderId, List<CartItem> cart, BigDecimal discountedTotal) {
        this(orderId, cart, discountedTotal, null, null, null, false, null);
    }

    public OrderContext withDiscountedTotal(BigDecimal value) {
        return new OrderContext(orderId, cart, value, shippingFee, tax, grandTotal, stockReserved, status);
    }

    public OrderContext withShippingFee(BigDecimal value) {
        return new OrderContext(orderId, cart, discountedTotal, value, tax, grandTotal, stockReserved, status);
    }

    public OrderContext withTax(BigDecimal value) {
        return new OrderContext(orderId, cart, discountedTotal, shippingFee, value, grandTotal, stockReserved, status);
    }

    public OrderContext withGrandTotal(BigDecimal value) {
        return new OrderContext(orderId, cart, discountedTotal, shippingFee, tax, value, stockReserved, status);
    }

    public OrderContext withStockReserved(boolean value) {
        return new OrderContext(orderId, cart, discountedTotal, shippingFee, tax, grandTotal, value, status);
    }

    public OrderContext withStatus(String value) {
        return new OrderContext(orderId, cart, discountedTotal, shippingFee, tax, grandTotal, stockReserved, value);
    }
}
