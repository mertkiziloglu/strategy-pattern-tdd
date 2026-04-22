package com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd;

import com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd.Product;
import com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd.RecommendationEngine;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RecommendationEngineTest {

    private final RecommendationEngine engine = new RecommendationEngine();

    // Outside-In 3. katman: saf unit test. Bagimliligi yok.
    // Input -> deterministik output kontrati.

    @Test
    @DisplayName("fiyat yakinligina gore siralanir, seed filtrelenir")
    void ordersByPriceProximity_excludingSeed() {
        // TODO: Product seed = new Product("s","S","books", new BigDecimal("10.00"));
        // Product a = new Product("a","A","books", new BigDecimal("9.00"));    // |-1|
        // Product b = new Product("b","B","books", new BigDecimal("12.00"));   // |+2|
        // Product c = new Product("c","C","books", new BigDecimal("10.50"));   // |+0.5|
        // List<Product> result = engine.topRelated(seed, List.of(a,b,c,seed), 5);
        // assertThat(result).containsExactly(c, a, b);
        // assertThat(result).doesNotContain(seed);
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("limit kadar eleman doner")
    void respectsLimit() {
        // TODO: 10 aday ver, limit=3, sonuc 3 eleman olsun
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("bos aday listesi -> bos sonuc")
    void emptyCandidates_returnsEmpty() {
        // TODO: assertThat(engine.topRelated(seed, List.of(), 5)).isEmpty();
        throw new UnsupportedOperationException("TODO: implement");
    }
}
