package com.mert.strategypatterntdd.roadmap.step01;

import com.mert.strategypatterntdd.strategy.CreditCardPaymentStrategy;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

// Step 1.1 — PaymentStrategy arayuzu + CreditCardPaymentStrategy.pay()
// RED: CreditCardPaymentStrategy sinifi yok -> derleme hatasi
// GREEN: PaymentStrategy arayuzunu + CreditCardPaymentStrategy'yi yaz, pay() gövdesini doldur
@Disabled("Step 1.1 — bu adima geldiginde @Disabled satirini sil")
class Step01CreditCardPayTest {

    @Test
    void pay_shouldReturnFormattedReceipt() {
        CreditCardPaymentStrategy strategy = new CreditCardPaymentStrategy();

        String result = strategy.pay(BigDecimal.valueOf(100.0));

        assertEquals("Paid 100.0 via CreditCard", result);
    }
}
