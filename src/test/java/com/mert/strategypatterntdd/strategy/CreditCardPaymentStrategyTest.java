package com.mert.strategypatterntdd.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

class CreditCardPaymentStrategyTest {

    @Test
    void pay_shouldReturnCreditCardReceipt() {
        CreditCardPaymentStrategy strategy = new CreditCardPaymentStrategy();

        String result = strategy.pay(BigDecimal.valueOf(100.0));

        assertEquals("Paid 100.0 via CreditCard", result);
    }
}
