package com.mert.strategypatterntdd.roadmap.step09;

import com.mert.strategypatterntdd.service.PaymentService;
import com.mert.strategypatterntdd.strategy.CreditCardPaymentStrategy;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Step 3.5 — Hata mesajinin icerigi: kullaniciya hangi type'i denedigini soylemeliyiz
// Step 3.4 mesaji zaten dogru yazildiysa bu test dogrudan YESIL gecer.
// Yine de ayri bir test olarak tutmak: mesaj kontrati kirildiginda fail etsin
@Disabled("Step 3.5 — bu adima geldiginde @Disabled satirini sil")
class Step09ServiceErrorMessageTest {

    @Test
    void processPayment_shouldIncludeTypeInErrorMessage() {
        PaymentService service = new PaymentService(List.of(new CreditCardPaymentStrategy()));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.processPayment("FOO", BigDecimal.valueOf(10.0))
        );
        assertEquals("Unsupported payment type: FOO", ex.getMessage());
    }
}
