package com.mert.interview.section02_designpatterns.case03_builder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// TODO: Fluent Builder API'si ile Order olusturun.
// build() cagrildiginda customerId, items ve shippingAddress zorunlu olmali; eksikse IllegalStateException.
// discountCode opsiyoneldir.
public class Order {

    private String customerId;
    private List<OrderItem> items;
    private String discountCode;
    private String shippingAddress;

    private Order() {
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<OrderItem> getItems() {
        return items == null ? Collections.emptyList() : Collections.unmodifiableList(items);
    }

    public String getDiscountCode() {
        return discountCode;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public static class Builder {

        private String customerId;
        private final List<OrderItem> items = new ArrayList<>();
        private String discountCode;
        private String shippingAddress;

        public Builder customerId(String customerId) {
            throw new UnsupportedOperationException("TODO: implement");
        }

        public Builder addItem(OrderItem item) {
            throw new UnsupportedOperationException("TODO: implement");
        }

        public Builder discountCode(String discountCode) {
            throw new UnsupportedOperationException("TODO: implement");
        }

        public Builder shippingAddress(String shippingAddress) {
            throw new UnsupportedOperationException("TODO: implement");
        }

        public Order build() {
            throw new UnsupportedOperationException("TODO: implement");
        }
    }
}
