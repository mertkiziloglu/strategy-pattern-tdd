package com.mert.strategypatterntdd.roadmap.step08;

import com.mert.strategypatterntdd.service.PaymentService;
import com.mert.strategypatterntdd.strategy.CreditCardPaymentStrategy;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

// Step 3.4 — Bilinmeyen type icin exception firlat
// RED: Map.get(type) null doner, .pay() cagrisi NullPointerException atar
// GREEN: if (strategy == null) throw new IllegalArgumentException("Unsupported payment type: " + type);
@Disabled("Step 3.4 — bu adima geldiginde @Disabled satirini sil")
class Step08ServiceUnknownTypeTest {

    @Test
    void processPayment_shouldThrowForUnknownType() {
        PaymentService service = new PaymentService(List.of(new CreditCardPaymentStrategy()));

        assertThrows(IllegalArgumentException.class,
                () -> service.processPayment("UNKNOWN", BigDecimal.valueOf(10.0)));
    }
}
