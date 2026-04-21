package com.mert.strategypatterntdd.strategy;

import java.math.BigDecimal;

public class CashPaymentStrategy implements PaymentStrategy {

    @Override
    public String pay(BigDecimal amount) {
        return "Paid " + amount + " in Cash";
    }

    @Override
    public String getType() {
        return "CASH";
    }

}
