package com.mert.strategypatterntdd.service;

import com.mert.strategypatterntdd.strategy.CreditCardPaymentStrategy;
import com.mert.strategypatterntdd.strategy.CryptoPaymentStrategy;
import com.mert.strategypatterntdd.strategy.PayPalPaymentStrategy;
import com.mert.strategypatterntdd.strategy.PaymentStrategy;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class PaymentServiceTest {

    @Test
    void processPayment_shouldUseCreditCardStrategy() {
        List<PaymentStrategy> strategies = List.of(
                new CreditCardPaymentStrategy(),
                new PayPalPaymentStrategy(),
                new CryptoPaymentStrategy()
        );
        PaymentService service = new PaymentService(strategies);

        String result = service.processPayment("CREDIT_CARD", BigDecimal.valueOf(100.0));

        assertEquals("Paid 100.0 via CreditCard", result);
    }

    @Test
    void processPayment_shouldRouteToCreditCardStrategy() {
        CreditCardPaymentStrategy creditCard = spy(new CreditCardPaymentStrategy());
        PayPalPaymentStrategy payPal = spy(new PayPalPaymentStrategy());
        CryptoPaymentStrategy crypto = spy(new CryptoPaymentStrategy());
        PaymentService service = new PaymentService(List.of(creditCard, payPal, crypto));

        service.processPayment("CREDIT_CARD", BigDecimal.valueOf(250.0));

        verify(creditCard, times(1)).pay(BigDecimal.valueOf(250.0));
        verify(payPal, never()).pay(any(BigDecimal.class));
        verify(crypto, never()).pay(any(BigDecimal.class));
    }

    @Test
    void processPayment_shouldThrowForUnknownType() {
        PaymentService service = new PaymentService(List.of(new CreditCardPaymentStrategy()));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.processPayment("UNKNOWN", BigDecimal.valueOf(10.0))
        );
        assertEquals("Unsupported payment type: UNKNOWN", ex.getMessage());
    }
}
