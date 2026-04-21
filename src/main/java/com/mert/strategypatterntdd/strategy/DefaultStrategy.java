package com.mert.strategypatterntdd.strategy;

import java.math.BigDecimal;

public class DefaultStrategy implements PaymentStrategy {

    @Override
    public String getType() {
        return "DEFAULT";
    }

    @Override
    public String pay(BigDecimal amount) {
        return "Paid " + amount + " via Default Strategy";
    }
}
