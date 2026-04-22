package com.mert.strategypatterntdd.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.mert.strategypatterntdd.model.PaymentRequest;

class MaxAmountValidationHandlerTest {

    private static final BigDecimal LIMIT = BigDecimal.valueOf(10_000);

    @Test
    void handle_shouldReturnErrorWhenAmountExceedsLimit() {
        MaxAmountValidationHandler handler = new MaxAmountValidationHandler(LIMIT);

        String result = handler.handle(new PaymentRequest("CreditCard", BigDecimal.valueOf(10_001)));

        assertEquals("Amount exceeds limit: 10000", result);
    }

    @Test
    void handle_shouldReturnNullWhenAmountWithinLimit() {
        MaxAmountValidationHandler handler = new MaxAmountValidationHandler(LIMIT);

        String result = handler.handle(new PaymentRequest("CreditCard", BigDecimal.valueOf(10_000)));

        assertNull(result);
    }
}
