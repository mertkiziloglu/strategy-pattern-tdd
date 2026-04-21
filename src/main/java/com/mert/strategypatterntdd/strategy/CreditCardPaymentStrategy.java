package com.mert.strategypatterntdd.strategy;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class CreditCardPaymentStrategy implements PaymentStrategy {

    public static final String TYPE = "CREDIT_CARD";

    @Override
    public String getType() {
        return TYPE;
    }

    @Override
    public String pay(BigDecimal amount) {
        return "Paid " + amount + " via CreditCard";
    }
}
