package com.mert.strategypatterntdd.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class CashPaymentStrategyTest {

    @Test
    void pay_shouldReturnCashReceipt() {
        CashPaymentStrategy strategy = new CashPaymentStrategy();
        String result = strategy.pay(BigDecimal.valueOf(50.0));
        assertEquals("Paid 50.0 in Cash", result);

    }
    
}
