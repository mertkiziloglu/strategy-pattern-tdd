package com.mert.interview.section08_advanced_tdd.case02_triangulation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DiscountTest {

    private final Discount discount = new Discount();

    // ---------- Test 1: naif hardcoded cozum yeterli ----------
    @Test
    @DisplayName("STANDARD tier: subtotal aynen doner (hardcoded 'return subtotal' yeterli)")
    void standardTier_returnsSubtotalUnchanged() {
        BigDecimal result = discount.calculate(new BigDecimal("100.00"), "STANDARD");

        assertThat(result).isEqualByComparingTo("100.00");
    }

    // ---------- Test 2: artik tier'a bakmak zorunda ----------
    // @Test
    // @DisplayName("SILVER tier: %5 indirim (100 -> 95)")
    // void silverTier_appliesFivePercent() {
    //     BigDecimal result = discount.calculate(new BigDecimal("100.00"), "SILVER");
    //
    //     assertThat(result).isEqualByComparingTo("95.00");
    // }

    // ---------- Test 3: genelleme zorlayicisi ----------
    // @Test
    // @DisplayName("GOLD tier: %10 indirim (200 -> 180)")
    // void goldTier_appliesTenPercent() {
    //     BigDecimal result = discount.calculate(new BigDecimal("200.00"), "GOLD");
    //
    //     assertThat(result).isEqualByComparingTo("180.00");
    // }

    // ---------- Test 4: parametreli — formulu pinler ----------
    // @ParameterizedTest
    // @CsvSource({
    //     "100.00, STANDARD, 100.00",
    //     "100.00, SILVER,   95.00",
    //     "100.00, GOLD,     90.00",
    //     "100.00, PLATINUM, 85.00",
    //     "250.00, SILVER,   237.50",
    //     "1000.00, PLATINUM, 850.00"
    // })
    // @DisplayName("tum tier x subtotal kombinasyonlari formule uyar")
    // void allTiers_applyExpectedFormula(String subtotal, String tier, String expected) {
    //     BigDecimal result = discount.calculate(new BigDecimal(subtotal), tier);
    //
    //     assertThat(result).isEqualByComparingTo(expected);
    // }

    // ---------- Test 5: hata yolu ----------
    // @Test
    // @DisplayName("bilinmeyen tier: IllegalArgumentException firlatir")
    // void unknownTier_throws() {
    //     assertThatThrownBy(() -> discount.calculate(new BigDecimal("100.00"), "DIAMOND"))
    //         .isInstanceOf(IllegalArgumentException.class);
    // }
}
