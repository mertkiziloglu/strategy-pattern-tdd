package com.mert.strategypatterntdd.roadmap.step05;

import com.mert.strategypatterntdd.service.PaymentService;
import com.mert.strategypatterntdd.strategy.CreditCardPaymentStrategy;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Step 3.1 — PaymentService ilk hali (tek strateji)
// RED: PaymentService yok
// GREEN: minimum kod — List<PaymentStrategy> alan constructor + processPayment(type, amount)
// HILE SERBEST: strategies.get(0).pay(amount) yazmak bu adimda yeter, cunku tek strategy var
@Disabled("Step 3.1 — bu adima geldiginde @Disabled satirini sil")
class Step05ServiceSingleStrategyTest {

    @Test
    void processPayment_shouldCallTheOnlyStrategy() {
        PaymentService service = new PaymentService(List.of(new CreditCardPaymentStrategy()));

        assertEquals("Paid 100.0 via CreditCard", service.processPayment("CREDIT_CARD",  BigDecimal.valueOf(100.0)));
    }
}
