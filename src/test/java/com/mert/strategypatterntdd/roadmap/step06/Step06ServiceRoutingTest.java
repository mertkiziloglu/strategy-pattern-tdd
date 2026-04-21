package com.mert.strategypatterntdd.roadmap.step06;

import com.mert.strategypatterntdd.service.PaymentService;
import com.mert.strategypatterntdd.strategy.CreditCardPaymentStrategy;
import com.mert.strategypatterntdd.strategy.CryptoPaymentStrategy;
import com.mert.strategypatterntdd.strategy.PayPalPaymentStrategy;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Step 3.2 — Birden fazla strateji arasindan type'a gore dogruyu secme
// RED: Step 3.1'deki "strategies.get(0)" hilesi simdi fail verir — PAYPAL isteyip CreditCard cevabi alirsin
// GREEN: Constructor'da List -> Map<String, PaymentStrategy>; processPayment'ta strategies.get(type).pay(amount)
@Disabled("Step 3.2 — bu adima geldiginde @Disabled satirini sil")
class Step06ServiceRoutingTest {

    @Test
    void processPayment_shouldRouteByType() {
        PaymentService service = new PaymentService(List.of(
                new CreditCardPaymentStrategy(),
                new PayPalPaymentStrategy(),
                new CryptoPaymentStrategy()
        ));

        assertEquals("Paid 50.0 via PayPal", service.processPayment("PAYPAL", BigDecimal.valueOf(50.0)));
        assertEquals("Paid 75.0 via Crypto", service.processPayment("CRYPTO", BigDecimal.valueOf(75.0)));
        assertEquals("Paid 100.0 via CreditCard", service.processPayment("CREDIT_CARD", BigDecimal.valueOf(100.0)));
    }
}
