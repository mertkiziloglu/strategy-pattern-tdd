package com.mert.interview.section08_advanced_tdd.case04_test_data_builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class OrderTestDataBuilder {

    // TODO: sensible defaults:
    //   id = "o-1"
    //   customer = CustomerTestDataBuilder.aCustomer().build()
    //   items = bir tane: new OrderItem("SKU-1","Kitap",1, new BigDecimal("10.00"))
    //   discount = BigDecimal.ZERO
    //   createdAt = Instant.parse("2026-01-01T00:00:00Z")
    private String id;
    private Customer customer;
    private List<OrderItem> items = new ArrayList<>();
    private BigDecimal discount;
    private Instant createdAt;

    public static OrderTestDataBuilder anOrder() {
        throw new UnsupportedOperationException("TODO: implement factory with defaults");
    }

    public OrderTestDataBuilder withId(String id) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public OrderTestDataBuilder withCustomer(Customer customer) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public OrderTestDataBuilder withItem(OrderItem item) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public OrderTestDataBuilder withItems(List<OrderItem> items) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public OrderTestDataBuilder withDiscount(BigDecimal discount) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public OrderTestDataBuilder withCreatedAt(Instant createdAt) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public Order build() {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
