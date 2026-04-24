package com.mert.interview.section01_datastructures.case04_top_k_frequent;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ProductFrequencyAnalyzerTest {

    private final ProductFrequencyAnalyzer analyzer = new ProductFrequencyAnalyzer();

    @Test
    @DisplayName("Normal durum: en sik tekrar eden k urun dondurulur")
    void normalCase() {
        List<String> purchases = List.of(
                "SKU-A", "SKU-B", "SKU-A", "SKU-C", "SKU-A",
                "SKU-B", "SKU-D"
        );

        List<String> result = analyzer.topK(purchases, 2);

        assertThat(result).containsExactly("SKU-A", "SKU-B");
    }

    @Test
    @DisplayName("k benzersiz urun sayisindan buyukse tum urunler donulur")
    void kLargerThanUnique() {
        List<String> purchases = List.of("X", "Y", "X");

        List<String> result = analyzer.topK(purchases, 10);

        assertThat(result).containsExactly("X", "Y");
    }

    @Test
    @DisplayName("Esit frekansta alfabetik siralama uygulanir")
    void tiesBreakAlphabetically() {
        List<String> purchases = List.of("banana", "apple", "cherry", "banana", "apple", "cherry");

        List<String> result = analyzer.topK(purchases, 3);

        assertThat(result).containsExactly("apple", "banana", "cherry");
    }

    @Test
    @DisplayName("Bos liste icin bos sonuc donulur")
    void emptyInput() {
        List<String> result = analyzer.topK(Collections.emptyList(), 3);

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("k sifir ise bos liste donulur")
    void kZero() {
        List<String> result = analyzer.topK(List.of("A", "B", "A"), 0);

        assertThat(result).isEmpty();
    }
}
