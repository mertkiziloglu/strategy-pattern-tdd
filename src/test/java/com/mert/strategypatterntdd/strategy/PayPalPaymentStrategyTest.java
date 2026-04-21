package com.mert.strategypatterntdd.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

class PayPalPaymentStrategyTest {

    @Test
    void pay_shouldReturnPayPalReceipt() {
        PayPalPaymentStrategy strategy = new PayPalPaymentStrategy();

        String result = strategy.pay(BigDecimal.valueOf(50.0));

        assertEquals("Paid 50.0 via PayPal", result);
    }
}
