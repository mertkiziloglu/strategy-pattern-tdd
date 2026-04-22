package com.mert.interview.section05_streams.case01_order_analytics;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderAnalyticsTest {

    private final OrderAnalytics analytics = new OrderAnalytics();

    private static List<Order> sampleOrders() {
        return List.of(
                new Order("o1", "c1", "Electronics", new BigDecimal("1000.00"), OrderStatus.PAID),
                new Order("o2", "c1", "Electronics", new BigDecimal("500.00"), OrderStatus.SHIPPED),
                new Order("o3", "c2", "Books", new BigDecimal("120.00"), OrderStatus.PAID),
                new Order("o4", "c2", "Books", new BigDecimal("80.00"), OrderStatus.CANCELLED),
                new Order("o5", "c3", "Electronics", new BigDecimal("2000.00"), OrderStatus.PAID),
                new Order("o6", "c3", "Home", new BigDecimal("300.00"), OrderStatus.CREATED),
                new Order("o7", "c4", "Books", new BigDecimal("250.00"), OrderStatus.SHIPPED),
                new Order("o8", "c1", "Home", new BigDecimal("400.00"), OrderStatus.CANCELLED));
    }

    @Test
    @DisplayName("Kategori bazli ciro sadece PAID ve SHIPPED siparisleri toplar")
    void revenueByCategoryExcludesOtherStatuses() {
        Map<String, BigDecimal> result = analytics.totalRevenueByCategory(sampleOrders());

        assertThat(result).hasSize(2);
        assertThat(result.get("Electronics")).isEqualByComparingTo("3500.00");
        assertThat(result.get("Books")).isEqualByComparingTo("370.00");
        assertThat(result).doesNotContainKey("Home");
    }

    @Test
    @DisplayName("Bos liste icin kategori ciro bos map doner")
    void revenueByCategoryEmpty() {
        assertThat(analytics.totalRevenueByCategory(List.of())).isEmpty();
    }

    @Test
    @DisplayName("Statuye gore sayim tum statuleri sayar")
    void countByStatus() {
        Map<OrderStatus, Long> result = analytics.countByStatus(sampleOrders());

        assertThat(result.get(OrderStatus.PAID)).isEqualTo(3L);
        assertThat(result.get(OrderStatus.SHIPPED)).isEqualTo(2L);
        assertThat(result.get(OrderStatus.CANCELLED)).isEqualTo(2L);
        assertThat(result.get(OrderStatus.CREATED)).isEqualTo(1L);
    }

    @Test
    @DisplayName("En iyi N musteri ciroya gore azalan sira ile doner")
    void topNCustomers() {
        List<String> top2 = analytics.topNCustomersByRevenue(sampleOrders(), 2);

        // Electronics + Books gelirleri (yalniz PAID/SHIPPED):
        // c1: 1000 + 500 = 1500
        // c2: 120
        // c3: 2000 (yalniz Electronics, Home CREATED haric)
        // c4: 250
        // Siralama: c3, c1
        assertThat(top2).containsExactly("c3", "c1");
    }

    @Test
    @DisplayName("N istenen sayidan fazla olsa bile var olan tum musterileri doner")
    void topNLargerThanCustomerCount() {
        List<String> all = analytics.topNCustomersByRevenue(sampleOrders(), 100);
        assertThat(all).containsExactly("c3", "c1", "c4", "c2");
    }

    @Test
    @DisplayName("N sifir olursa bos liste doner")
    void topZeroReturnsEmpty() {
        assertThat(analytics.topNCustomersByRevenue(sampleOrders(), 0)).isEmpty();
    }

    @Test
    @DisplayName("Ortalama siparis tutari CANCELLED siparisleri haric")
    void averageOrderValueSkipsCancelled() {
        BigDecimal avg = analytics.averageOrderValue(sampleOrders());

        // Kullanilacaklar (CANCELLED haric): 1000, 500, 120, 2000, 300, 250 = 4170; count 6
        // 4170 / 6 = 695.00
        assertThat(avg).isEqualByComparingTo("695.00");
    }

    @Test
    @DisplayName("Bos liste icin ortalama 0 doner")
    void averageOrderValueEmptyIsZero() {
        assertThat(analytics.averageOrderValue(List.of())).isEqualByComparingTo("0");
    }

    @Test
    @DisplayName("Tum siparisler CANCELLED ise ortalama 0 doner")
    void averageOrderValueAllCancelledIsZero() {
        List<Order> all = List.of(
                new Order("x1", "c1", "A", new BigDecimal("100"), OrderStatus.CANCELLED),
                new Order("x2", "c2", "A", new BigDecimal("200"), OrderStatus.CANCELLED));
        assertThat(analytics.averageOrderValue(all)).isEqualByComparingTo("0");
    }

    @Test
    @DisplayName("Null liste IllegalArgumentException")
    void nullListThrows() {
        assertThatThrownBy(() -> analytics.totalRevenueByCategory(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> analytics.countByStatus(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> analytics.topNCustomersByRevenue(null, 3))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> analytics.averageOrderValue(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Negatif N IllegalArgumentException")
    void negativeNThrows() {
        assertThatThrownBy(() -> analytics.topNCustomersByRevenue(sampleOrders(), -1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
