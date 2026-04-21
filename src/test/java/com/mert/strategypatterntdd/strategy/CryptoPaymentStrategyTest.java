package com.mert.strategypatterntdd.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

class CryptoPaymentStrategyTest {

    @Test
    void pay_shouldReturnCryptoReceipt() {
        CryptoPaymentStrategy strategy = new CryptoPaymentStrategy();

        String result = strategy.pay(BigDecimal.valueOf(250.0));

        assertEquals("Paid 250.0 via Crypto", result);
    }
}
