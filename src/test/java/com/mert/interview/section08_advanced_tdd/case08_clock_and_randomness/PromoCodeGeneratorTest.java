package com.mert.interview.section08_advanced_tdd.case08_clock_and_randomness;

import com.mert.interview.section08_advanced_tdd.case08_clock_and_randomness.PromoCode;
import com.mert.interview.section08_advanced_tdd.case08_clock_and_randomness.PromoCodeGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.UUID;

class PromoCodeGeneratorTest {

    private static final Instant FIXED = Instant.parse("2026-01-01T00:00:00Z");
    private static final UUID FIXED_UUID = UUID.fromString("12345678-1234-1234-1234-123456789012");

    private final Clock fixedClock = Clock.fixed(FIXED, ZoneOffset.UTC);
    private final PromoCodeGenerator generator = new PromoCodeGenerator(fixedClock, () -> FIXED_UUID);

    @Test
    @DisplayName("kod UUID'nin ilk 8 hex karakterini buyuk harfle kullanir")
    void codeDerivesFromUuidPrefix() {
        // TODO: PromoCode c = generator.generate("u1");
        //       assertThat(c.code()).isEqualTo("PROMO-12345678");
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("issuedAt == clock.instant()")
    void issuedAtIsClockNow() {
        // TODO: assertThat(c.issuedAt()).isEqualTo(FIXED);
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("expiresAt == issuedAt + 7 gun")
    void expiresInSevenDays() {
        // TODO: assertThat(c.expiresAt()).isEqualTo(Instant.parse("2026-01-08T00:00:00Z"));
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("farkli UUID supplier -> farkli kod, ama zaman sabit kalir")
    void differentUuidChangesCodeButNotTime() {
        // TODO: PromoCodeGenerator other = new PromoCodeGenerator(fixedClock,
        //     () -> UUID.fromString("abcdefab-0000-0000-0000-000000000000"));
        // assertThat(other.generate("u1").code()).isEqualTo("PROMO-ABCDEFAB");
        // assertThat(other.generate("u1").issuedAt()).isEqualTo(FIXED);
        throw new UnsupportedOperationException("TODO: implement");
    }
}
