package com.mert.strategypatterntdd.roadmap.step04;

import com.mert.strategypatterntdd.strategy.CryptoPaymentStrategy;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Step 2.2 — CryptoPaymentStrategy
// RED: sinif yok
// GREEN: CryptoPaymentStrategy implements PaymentStrategy; TYPE="CRYPTO", pay -> "Paid X via Crypto"
// REFACTOR: Uc strategy tamamlandi. Henuz abstract base sinifa ihtiyac yok — duplication kucuk
@Disabled("Step 2.2 — bu adima geldiginde @Disabled satirini sil")
class Step04CryptoStrategyTest {

    @Test
    void pay_shouldReturnCryptoReceipt() {
        assertEquals("Paid 75.0 via Crypto", new CryptoPaymentStrategy().pay(BigDecimal.valueOf(75.0)));
    }

    @Test
    void getType_shouldReturnCrypto() {
        assertEquals("CRYPTO", new CryptoPaymentStrategy().getType());
    }
}
