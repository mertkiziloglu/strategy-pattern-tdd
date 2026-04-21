package com.mert.strategypatterntdd.roadmap.step03;

import com.mert.strategypatterntdd.strategy.PayPalPaymentStrategy;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

// Step 2.1 — PayPalPaymentStrategy
// RED: sinif yok
// GREEN: PayPalPaymentStrategy implements PaymentStrategy; TYPE="PAYPAL", pay -> "Paid X via PayPal"
@Disabled("Step 2.1 — bu adima geldiginde @Disabled satirini sil")
class Step03PayPalStrategyTest {

    @Test
    void pay_shouldReturnPayPalReceipt() {
        assertEquals("Paid 50.0 via PayPal", new PayPalPaymentStrategy().pay(BigDecimal.valueOf(50.0)));
    }

    @Test
    void getType_shouldReturnPayPal() {
        assertEquals("PAYPAL", new PayPalPaymentStrategy().getType());
    }
}
