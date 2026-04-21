package com.mert.strategypatterntdd.roadmap.step07;

import com.mert.strategypatterntdd.service.PaymentService;
import com.mert.strategypatterntdd.strategy.CreditCardPaymentStrategy;
import com.mert.strategypatterntdd.strategy.CryptoPaymentStrategy;
import com.mert.strategypatterntdd.strategy.PayPalPaymentStrategy;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

// Step 3.3 — Davranissal dogrulama: sadece dogru strategy'nin pay()'i cagrilmis olmali
// Regresyon korumasi: baska bir strategy yanlislikla devreye girerse test fail eder
// Step 3.2'de kod dogru yazildiysa bu test dogrudan YESIL gecer
@Disabled("Step 3.3 — bu adima geldiginde @Disabled satirini sil")
class Step07ServiceVerifyRoutingTest {

    @Test
    void processPayment_shouldRouteToCreditCardStrategy() {
        CreditCardPaymentStrategy creditCard = spy(new CreditCardPaymentStrategy());
        PayPalPaymentStrategy payPal = spy(new PayPalPaymentStrategy());
        CryptoPaymentStrategy crypto = spy(new CryptoPaymentStrategy());
        PaymentService service = new PaymentService(List.of(creditCard, payPal, crypto));

        service.processPayment("CREDIT_CARD", BigDecimal.valueOf(250.0));

        verify(creditCard, times(1)).pay(BigDecimal.valueOf(250.0));
        verify(payPal, never()).pay(BigDecimal.valueOf(250.0));
        verify(crypto, never()).pay(BigDecimal.valueOf(250.0));
    }
}
