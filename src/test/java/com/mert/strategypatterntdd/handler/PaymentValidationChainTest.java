package com.mert.strategypatterntdd.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.mert.strategypatterntdd.model.PaymentRequest;

class PaymentValidationChainTest {

    private PaymentValidationChain defaultChain() {
        return new PaymentValidationChain(List.of(
                new AmountValidationHandler(),
                new MaxAmountValidationHandler(BigDecimal.valueOf(10_000))
        ));
    }

    @Test
    void firstError_shouldBeEmptyWhenAllHandlersPass() {
        Optional<String> result = defaultChain()
                .firstError(new PaymentRequest("CreditCard", BigDecimal.valueOf(100)));

        assertTrue(result.isEmpty());
    }

    @Test
    void firstError_shouldReturnEarliestErrorWhenMultipleHandlersFail() {
        Optional<String> result = defaultChain()
                .firstError(new PaymentRequest("CreditCard", BigDecimal.valueOf(-5)));

        assertEquals(Optional.of("Amount must be positive"), result);
    }

    @Test
    void firstError_shouldSkipEarlierHandlersAndReturnLaterError() {
        Optional<String> result = defaultChain()
                .firstError(new PaymentRequest("CreditCard", BigDecimal.valueOf(20_000)));

        assertEquals(Optional.of("Amount exceeds limit: 10000"), result);
    }
}
