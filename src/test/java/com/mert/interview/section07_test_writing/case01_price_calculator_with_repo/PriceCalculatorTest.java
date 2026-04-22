package com.mert.interview.section07_test_writing.case01_price_calculator_with_repo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;

class PriceCalculatorTest {

    // TODO: Mockito kurulumu
    // @ExtendWith(MockitoExtension.class) ekleyin
    // @Mock ProductRepository productRepository;
    // @InjectMocks PriceCalculator priceCalculator;
    // veya manuel: this.priceCalculator = new PriceCalculator(productRepository);

    @Test
    @DisplayName("Mutlu yol: iki urunlu sepet toplami qty*price toplamina esittir")
    void happyPath_calculatesTotal() {
        /*
         * TODO:
         * 1) Product p1 = new Product("p1", "Kitap", new BigDecimal("50.00"), true);
         * 2) Product p2 = new Product("p2", "Kalem", new BigDecimal("10.00"), true);
         * 3) when(productRepository.findAllByIds(anyList())).thenReturn(List.of(p1, p2));
         * 4) Map<String, Integer> basket = Map.of("p1", 2, "p2", 3);
         * 5) BigDecimal total = priceCalculator.calculateBasketTotal(basket);
         * 6) assertThat(total).isEqualByComparingTo("130.00");
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("Tek urun: fiyat * miktar doner")
    void singleProduct_returnsPriceTimesQuantity() {
        /*
         * TODO:
         * 1) Product p = new Product("p1", "Kulaklik", new BigDecimal("200.00"), true);
         * 2) when(productRepository.findAllByIds(anyList())).thenReturn(List.of(p));
         * 3) BigDecimal total = priceCalculator.calculateBasketTotal(Map.of("p1", 3));
         * 4) assertThat(total).isEqualByComparingTo("600.00");
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("Urun bulunamazsa ProductNotFoundException firlatilir")
    void productNotFound_throwsProductNotFoundException() {
        /*
         * TODO:
         * 1) Sepette "p1" ve "p2" olsun ama repository sadece p1'i dondursun.
         * 2) assertThatThrownBy(() -> priceCalculator.calculateBasketTotal(Map.of("p1", 1, "p2", 1)))
         *    .isInstanceOf(ProductNotFoundException.class)
         *    .hasMessageContaining("p2");
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("Urun stokta degilse OutOfStockException firlatilir")
    void outOfStock_throwsOutOfStockException() {
        /*
         * TODO:
         * 1) Product p = new Product("p1", "Tisort", new BigDecimal("100.00"), false);
         * 2) when(productRepository.findAllByIds(anyList())).thenReturn(List.of(p));
         * 3) assertThatThrownBy(() -> priceCalculator.calculateBasketTotal(Map.of("p1", 1)))
         *    .isInstanceOf(OutOfStockException.class);
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("Repository dogru id listesi ile cagrilir")
    void repository_isCalledWithCorrectIds() {
        /*
         * TODO:
         * 1) when(productRepository.findAllByIds(anyList())).thenReturn(List.of(
         *       new Product("p1", "X", new BigDecimal("1.00"), true),
         *       new Product("p2", "Y", new BigDecimal("2.00"), true)));
         * 2) priceCalculator.calculateBasketTotal(Map.of("p1", 1, "p2", 1));
         * 3) ArgumentCaptor<List<String>> captor = ArgumentCaptor.forClass(List.class);
         * 4) verify(productRepository).findAllByIds(captor.capture());
         * 5) assertThat(captor.getValue()).containsExactlyInAnyOrder("p1", "p2");
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("Bos sepet sifir doner ve repository cagrilmaz")
    void emptyBasket_returnsZero() {
        /*
         * TODO:
         * 1) BigDecimal total = priceCalculator.calculateBasketTotal(Map.of());
         * 2) assertThat(total).isEqualByComparingTo("0");
         * 3) verifyNoInteractions(productRepository);
         */
        fail("not implemented");
    }
}
