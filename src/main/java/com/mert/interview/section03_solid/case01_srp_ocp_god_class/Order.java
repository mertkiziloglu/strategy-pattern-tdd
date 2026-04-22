package com.mert.interview.section03_solid.case01_srp_ocp_god_class;

import java.math.BigDecimal;

public class Order {

    private final String id;
    private final String customerId;
    private final BigDecimal amount;

    public Order(String id, String customerId, BigDecimal amount) {
        this.id = id;
        this.customerId = customerId;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
