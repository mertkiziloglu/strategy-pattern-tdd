package com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd;

import com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd.ProductRepository;
import com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd.RecommendationEngine;
import com.mert.interview.section08_advanced_tdd.case07_outside_in_tdd.RecommendationService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RecommendationServiceTest {

    @Mock
    ProductRepository productRepository;

    @Mock
    RecommendationEngine engine;

    @InjectMocks
    RecommendationService service;

    // Outside-In 2. katman: ic iskelet. Repository VE Engine mock;
    // service'in koordinasyon davranisini dogrula.

    @Test
    @DisplayName("urun yoksa NoSuchElementException, engine cagrilmaz")
    void throws_whenSeedNotFound() {
        // TODO: when(productRepository.findById("p1")).thenReturn(Optional.empty());
        // assertThatThrownBy(() -> service.recommendFor("p1")).isInstanceOf(NoSuchElementException.class);
        // verifyNoInteractions(engine);
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("urun varsa: category ile adaylar alinir, seed kendisi filtrelenir, engine.topRelated cagrilir")
    void delegatesToEngine_withFilteredCandidates() {
        // TODO: Product seed = new Product("p1","Seed","books", new BigDecimal("10.00"));
        // when(productRepository.findById("p1")).thenReturn(Optional.of(seed));
        // when(productRepository.findByCategory("books")).thenReturn(List.of(seed, c2, c3));
        // when(engine.topRelated(eq(seed), argThat(list -> !list.contains(seed)), eq(5))).thenReturn(List.of(c2));
        // assertThat(service.recommendFor("p1")).containsExactly(c2);
        throw new UnsupportedOperationException("TODO: implement");
    }
}
