package com.mert.strategypatterntdd.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.mert.strategypatterntdd.model.PaymentRequest;

class AmountValidationHandlerTest {

    @Test
    void handle_shouldReturnErrorForNegativeAmount() {
        AmountValidationHandler handler = new AmountValidationHandler();

        String result = handler.handle(new PaymentRequest("CreditCard", BigDecimal.valueOf(-10)));

        assertEquals("Amount must be positive", result);
    }
}
