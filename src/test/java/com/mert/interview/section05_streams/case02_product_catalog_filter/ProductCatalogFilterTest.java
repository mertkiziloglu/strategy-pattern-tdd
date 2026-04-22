package com.mert.interview.section05_streams.case02_product_catalog_filter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductCatalogFilterTest {

    private final ProductCatalogFilter filter = new ProductCatalogFilter();

    private static List<Product> catalog() {
        return List.of(
                new Product("1", "iPhone 15", "Electronics", new BigDecimal("60000"), 20, 4.8),
                new Product("2", "MacBook", "Electronics", new BigDecimal("90000"), 5, 4.9),
                new Product("3", "Java Book", "Books", new BigDecimal("250"), 100, 4.5),
                new Product("4", "Clean Code", "Books", new BigDecimal("400"), 0, 4.7),
                new Product("5", "Coffee Maker", "Home", new BigDecimal("1500"), 15, 4.1),
                new Product("6", "Blender", "Home", new BigDecimal("800"), 8, 3.9),
                new Product("7", "AirPods", "Electronics", new BigDecimal("5000"), 50, 4.6));
    }

    @Test
    @DisplayName("Tum kriterler null ise tum urunler orijinal sira ile doner")
    void emptyCriteriaReturnsAll() {
        ProductFilterCriteria c = new ProductFilterCriteria(null, null, null, null, null, null);
        List<Product> result = filter.filter(catalog(), c);

        assertThat(result).hasSize(7);
        assertThat(result.get(0).id()).isEqualTo("1");
        assertThat(result.get(6).id()).isEqualTo("7");
    }

    @Test
    @DisplayName("Sadece kategori filtresi")
    void filterByCategory() {
        ProductFilterCriteria c = new ProductFilterCriteria("Books", null, null, null, null, null);
        List<Product> result = filter.filter(catalog(), c);

        assertThat(result).extracting(Product::id).containsExactlyInAnyOrder("3", "4");
    }

    @Test
    @DisplayName("Fiyat araligi (min ve max) inclusive calisir")
    void filterByPriceRangeInclusive() {
        ProductFilterCriteria c = new ProductFilterCriteria(
                null, new BigDecimal("250"), new BigDecimal("1500"), null, null, null);
        List<Product> result = filter.filter(catalog(), c);

        assertThat(result).extracting(Product::id).containsExactlyInAnyOrder("3", "4", "5", "6");
    }

    @Test
    @DisplayName("Min stok filtresi")
    void filterByMinStock() {
        ProductFilterCriteria c = new ProductFilterCriteria(null, null, null, 10, null, null);
        List<Product> result = filter.filter(catalog(), c);

        assertThat(result).extracting(Product::id).containsExactlyInAnyOrder("1", "3", "5", "7");
    }

    @Test
    @DisplayName("Min rating filtresi")
    void filterByMinRating() {
        ProductFilterCriteria c = new ProductFilterCriteria(null, null, null, null, 4.6, null);
        List<Product> result = filter.filter(catalog(), c);

        assertThat(result).extracting(Product::id).containsExactlyInAnyOrder("1", "2", "4", "7");
    }

    @Test
    @DisplayName("Kombinasyon: Electronics, minPrice 1000, minStock 10, minRating 4.5")
    void combinationAnd() {
        ProductFilterCriteria c = new ProductFilterCriteria(
                "Electronics", new BigDecimal("1000"), null, 10, 4.5, null);
        List<Product> result = filter.filter(catalog(), c);

        // iPhone: 60k/20/4.8 OK; MacBook: stok 5 eliminated; AirPods: 5000/50/4.6 OK
        assertThat(result).extracting(Product::id).containsExactlyInAnyOrder("1", "7");
    }

    @Test
    @DisplayName("PRICE_ASC siralamasi")
    void sortPriceAsc() {
        ProductFilterCriteria c = new ProductFilterCriteria(null, null, null, null, null, SortBy.PRICE_ASC);
        List<Product> result = filter.filter(catalog(), c);

        assertThat(result).extracting(Product::id).containsExactly("3", "4", "6", "5", "7", "1", "2");
    }

    @Test
    @DisplayName("PRICE_DESC siralamasi")
    void sortPriceDesc() {
        ProductFilterCriteria c = new ProductFilterCriteria(null, null, null, null, null, SortBy.PRICE_DESC);
        List<Product> result = filter.filter(catalog(), c);

        assertThat(result).extracting(Product::id).containsExactly("2", "1", "7", "5", "6", "4", "3");
    }

    @Test
    @DisplayName("RATING_DESC siralamasi")
    void sortRatingDesc() {
        ProductFilterCriteria c = new ProductFilterCriteria(null, null, null, null, null, SortBy.RATING_DESC);
        List<Product> result = filter.filter(catalog(), c);

        // ratings: 4.9(2), 4.8(1), 4.7(4), 4.6(7), 4.5(3), 4.1(5), 3.9(6)
        assertThat(result).extracting(Product::id).containsExactly("2", "1", "4", "7", "3", "5", "6");
    }

    @Test
    @DisplayName("NAME_ASC siralamasi")
    void sortNameAsc() {
        ProductFilterCriteria c = new ProductFilterCriteria(null, null, null, null, null, SortBy.NAME_ASC);
        List<Product> result = filter.filter(catalog(), c);

        assertThat(result).extracting(Product::name).isSorted();
    }

    @Test
    @DisplayName("Bos liste girdisi bos liste doner")
    void emptyInputReturnsEmpty() {
        ProductFilterCriteria c = new ProductFilterCriteria("Books", null, null, null, null, null);
        assertThat(filter.filter(List.of(), c)).isEmpty();
    }

    @Test
    @DisplayName("minPrice > maxPrice IllegalArgumentException")
    void invalidPriceRangeThrows() {
        ProductFilterCriteria c = new ProductFilterCriteria(
                null, new BigDecimal("1000"), new BigDecimal("500"), null, null, null);

        assertThatThrownBy(() -> filter.filter(catalog(), c))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Null liste IllegalArgumentException")
    void nullListThrows() {
        ProductFilterCriteria c = new ProductFilterCriteria(null, null, null, null, null, null);
        assertThatThrownBy(() -> filter.filter(null, c))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Null kriter IllegalArgumentException")
    void nullCriteriaThrows() {
        assertThatThrownBy(() -> filter.filter(catalog(), null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
