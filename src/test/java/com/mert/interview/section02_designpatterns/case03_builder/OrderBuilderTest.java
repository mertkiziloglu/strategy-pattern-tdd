package com.mert.interview.section02_designpatterns.case03_builder;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderBuilderTest {

    private static final OrderItem SAMPLE_ITEM =
            new OrderItem("SKU-1", 2, new BigDecimal("49.90"));

    @Test
    @DisplayName("Mutlu yol: zorunlu alanlar verildiginde Order olusur")
    void happyPath() {
        Order order = new Order.Builder()
                .customerId("C-1")
                .addItem(SAMPLE_ITEM)
                .shippingAddress("Istanbul, TR")
                .discountCode("SUMMER10")
                .build();

        assertThat(order.getCustomerId()).isEqualTo("C-1");
        assertThat(order.getItems()).containsExactly(SAMPLE_ITEM);
        assertThat(order.getShippingAddress()).isEqualTo("Istanbul, TR");
        assertThat(order.getDiscountCode()).isEqualTo("SUMMER10");
    }

    @Test
    @DisplayName("discountCode opsiyoneldir, verilmezse null kalir")
    void discountCodeIsOptional() {
        Order order = new Order.Builder()
                .customerId("C-2")
                .addItem(SAMPLE_ITEM)
                .shippingAddress("Ankara, TR")
                .build();

        assertThat(order.getDiscountCode()).isNull();
    }

    @Test
    @DisplayName("customerId eksikse IllegalStateException firlatir")
    void missingCustomerIdThrows() {
        Order.Builder builder = new Order.Builder()
                .addItem(SAMPLE_ITEM)
                .shippingAddress("Izmir, TR");

        assertThatThrownBy(builder::build)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("customerId");
    }

    @Test
    @DisplayName("customerId blank ise IllegalStateException firlatir")
    void blankCustomerIdThrows() {
        Order.Builder builder = new Order.Builder()
                .customerId("   ")
                .addItem(SAMPLE_ITEM)
                .shippingAddress("Bursa, TR");

        assertThatThrownBy(builder::build)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("customerId");
    }

    @Test
    @DisplayName("items bos ise IllegalStateException firlatir")
    void emptyItemsThrows() {
        Order.Builder builder = new Order.Builder()
                .customerId("C-3")
                .shippingAddress("Antalya, TR");

        assertThatThrownBy(builder::build)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("urun");
    }

    @Test
    @DisplayName("shippingAddress eksikse IllegalStateException firlatir")
    void missingAddressThrows() {
        Order.Builder builder = new Order.Builder()
                .customerId("C-4")
                .addItem(SAMPLE_ITEM);

        assertThatThrownBy(builder::build)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("shippingAddress");
    }

    @Test
    @DisplayName("Coklu addItem cagrisi tum kalemleri ekler")
    void addsMultipleItems() {
        OrderItem second = new OrderItem("SKU-2", 1, new BigDecimal("120.00"));

        Order order = new Order.Builder()
                .customerId("C-5")
                .addItem(SAMPLE_ITEM)
                .addItem(second)
                .shippingAddress("Istanbul, TR")
                .build();

        assertThat(order.getItems()).containsExactly(SAMPLE_ITEM, second);
    }
}
