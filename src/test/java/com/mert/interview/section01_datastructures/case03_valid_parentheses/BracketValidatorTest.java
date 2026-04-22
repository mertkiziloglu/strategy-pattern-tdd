package com.mert.interview.section01_datastructures.case03_valid_parentheses;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BracketValidatorTest {

    private final BracketValidator validator = new BracketValidator();

    @Test
    @DisplayName("Bos string gecerlidir")
    void emptyIsValid() {
        assertThat(validator.isValid("")).isTrue();
    }

    @Test
    @DisplayName("Tek cift parantez gecerlidir")
    void simplePairIsValid() {
        assertThat(validator.isValid("()")).isTrue();
    }

    @Test
    @DisplayName("Ardisik farkli tip parantezler gecerlidir")
    void sequentialMixedIsValid() {
        assertThat(validator.isValid("()[]{}")).isTrue();
    }

    @Test
    @DisplayName("Ic ice dogru sirali parantezler gecerlidir")
    void nestedIsValid() {
        assertThat(validator.isValid("{[]}")).isTrue();
    }

    @Test
    @DisplayName("Yanlis tip kapanis gecersizdir")
    void wrongTypeIsInvalid() {
        assertThat(validator.isValid("(]")).isFalse();
    }

    @Test
    @DisplayName("Ic ice yanlis sira gecersizdir")
    void wrongOrderIsInvalid() {
        assertThat(validator.isValid("([)]")).isFalse();
    }

    @Test
    @DisplayName("Kapatilmamis sol parantez gecersizdir")
    void unbalancedLeftIsInvalid() {
        assertThat(validator.isValid("(((")).isFalse();
    }

    @Test
    @DisplayName("Fazla sag parantez gecersizdir")
    void unbalancedRightIsInvalid() {
        assertThat(validator.isValid("}")).isFalse();
    }
}
