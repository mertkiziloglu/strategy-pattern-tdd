package com.mert.strategypatterntdd.roadmap.step02;

import com.mert.strategypatterntdd.strategy.CreditCardPaymentStrategy;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Step 1.2 — getType() metodu
// RED: arayuzde getType() yok, CreditCard'da da yok
// GREEN: PaymentStrategy arayuzune String getType() ekle; CreditCard'da "CREDIT_CARD" dondur
@Disabled("Step 1.2 — bu adima geldiginde @Disabled satirini sil")
class Step02CreditCardGetTypeTest {

    @Test
    void getType_shouldReturnCreditCard() {
        assertEquals("CREDIT_CARD", new CreditCardPaymentStrategy().getType());
    }
}
