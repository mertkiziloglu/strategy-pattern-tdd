package com.mert.interview.section08_advanced_tdd.case05_parameterized_tests;

import com.mert.interview.section08_advanced_tdd.case05_parameterized_tests.PasswordStrengthEvaluator;
import com.mert.interview.section08_advanced_tdd.case05_parameterized_tests.Strength;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

class PasswordStrengthEvaluatorTest {

    private final PasswordStrengthEvaluator evaluator = new PasswordStrengthEvaluator();

    // ---- 1) @CsvSource — basit tabular veri ----
    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
        // TODO: "parola, BEKLENEN_STRENGTH" seklinde en az 6 satir yaz.
        // Ornek: "abc, WEAK", "Abcdefgh, MEDIUM", "Abcdefg1, STRONG", "Abcdefg1!, STRONG", "Abcdefghijk1!, VERY_STRONG"
        "PLACEHOLDER, WEAK"
    })
    @DisplayName("CsvSource: parola-strength eslesmeleri")
    void evaluateReturnsExpectedStrength_csv(String password, Strength expected) {
        // TODO: assertThat(evaluator.evaluate(password)).isEqualTo(expected);
        throw new UnsupportedOperationException("TODO: implement");
    }

    // ---- 2) @MethodSource — karmasik durumlar ----
    static Stream<Arguments> complexCases() {
        // TODO: Stream.of(
        //   Arguments.of((String) null, Strength.WEAK),
        //   Arguments.of("", Strength.WEAK),
        //   Arguments.of("ALLUPPERSHORT", Strength.MEDIUM),
        //   Arguments.of("correct horse battery staple", Strength.VERY_STRONG),
        //   ...
        // );
        throw new UnsupportedOperationException("TODO: implement MethodSource");
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @MethodSource("complexCases")
    @DisplayName("MethodSource: null, bos, passphrase gibi karmasik durumlar")
    void evaluateHandlesComplexCases_methodSource(String password, Strength expected) {
        // TODO: assertThat(evaluator.evaluate(password)).isEqualTo(expected);
        throw new UnsupportedOperationException("TODO: implement");
    }

    // ---- 3) @EnumSource — her strength icin ornek var mi? ----
    @ParameterizedTest
    @EnumSource(Strength.class)
    @DisplayName("EnumSource: her Strength degeri icin temsili bir parola vardir")
    void everyStrengthHasRepresentativeExample_enumSource(Strength strength) {
        // TODO: Map/switch ile her enum'a bir ornek parola ata:
        //   WEAK -> "a", MEDIUM -> "Abcdefgh", STRONG -> "Abcdefg1!", VERY_STRONG -> "Abcdefghijk1!"
        //   assertThat(evaluator.evaluate(example)).isEqualTo(strength);
        throw new UnsupportedOperationException("TODO: implement");
    }
}
