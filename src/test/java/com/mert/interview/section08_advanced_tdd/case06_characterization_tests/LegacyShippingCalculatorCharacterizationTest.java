package com.mert.interview.section08_advanced_tdd.case06_characterization_tests;

import com.mert.interview.section08_advanced_tdd.case06_characterization_tests.LegacyShippingCalculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LegacyShippingCalculatorCharacterizationTest {

    // Refactor YAPMADAN once bu sinifin SU ANKI davranisini pinle.
    // "Dogru mu?" diye sorma; kod ne yapiyorsa ONU spec kabul et.
    // Girdi ver, gercek ciktiyi olc, aynen assertion olarak yapistir.
    // Testler yesil kalirsa, refactor guvenlidir.

    private final LegacyShippingCalculator sut = new LegacyShippingCalculator();

    @Test
    @DisplayName("hafif paket, yakin mesafe, standart musteri, kirilgan degil")
    void light_near_standard_notFragile() {
        // TODO: BigDecimal result = sut.calc(0.5, 10, false, false);
        //       assertThat(result).isEqualByComparingTo("<legacy kodu calistirip gozlemledigin deger>");
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("orta paket, yakin mesafe, premium")
    void medium_near_premium_notFragile() {
        // TODO: sut.calc(3.0, 40, true, false) -> gercek ciktiyi pinle
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("orta paket, orta mesafe, standart, kirilgan")
    void medium_mid_standard_fragile() {
        // TODO: sut.calc(7.0, 80, false, true)
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("agir paket, uzak mesafe, standart, kirilgan degil")
    void heavy_far_standard_notFragile() {
        // TODO: sut.calc(12.0, 300, false, false)
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("agir paket, uzak mesafe, premium, kirilgan")
    void heavy_far_premium_fragile() {
        // TODO: sut.calc(12.0, 300, true, true)
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("500km+ mesafe surcharge: standart musteride eklenir")
    void veryFar_standard_getsSurcharge() {
        // TODO: sut.calc(20.0, 600, false, false)
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("500km+ mesafe surcharge: premium musteride YOK")
    void veryFar_premium_noSurcharge() {
        // TODO: sut.calc(20.0, 600, true, false)
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("sinir: distance multiplier gecisi (d=50)")
    void boundary_distance50() {
        // TODO: sut.calc(1.0, 50, false, false)
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("sinir: weight 10 + distance 100 gecisleri aynı anda")
    void boundary_weight10_distance100() {
        // TODO: sut.calc(10.0, 100, false, false)
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("gecersiz giris (w<=0 veya d<=0) -> ZERO")
    void invalidInput_returnsZero() {
        // TODO: sut.calc(-1, 10, false, false) -> BigDecimal.ZERO
        //       sut.calc(1, 0,  false, false) -> BigDecimal.ZERO
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }

    @Test
    @DisplayName("minimum floor: hesaplanan deger 3'ten kucukse 3'e yukselir")
    void minimumFloor_enforced() {
        // TODO: cok hafif + premium kombinasyonu ile r<3 olmasi gereken senaryo
        throw new UnsupportedOperationException("TODO: pin current behavior");
    }
}
