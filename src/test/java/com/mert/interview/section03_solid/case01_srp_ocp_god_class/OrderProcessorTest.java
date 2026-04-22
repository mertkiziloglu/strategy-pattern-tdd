package com.mert.interview.section03_solid.case01_srp_ocp_god_class;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderProcessorTest {

    @Test
    @DisplayName("500 TL alti indirim uygulanmaz")
    void noDiscountBelow500() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o1", "c1", new BigDecimal("100"));

        BigDecimal total = processor.process(order, "credit", "email");

        assertThat(total).isEqualByComparingTo("100.00");
    }

    @Test
    @DisplayName("500 TL ve uzeri %5 indirim uygular")
    void fivePercentDiscountAt500() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o2", "c1", new BigDecimal("500"));

        BigDecimal total = processor.process(order, "credit", "email");

        assertThat(total).isEqualByComparingTo("475.00");
    }

    @Test
    @DisplayName("1000 TL ve uzeri %10 indirim uygular")
    void tenPercentDiscountAt1000() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o3", "c1", new BigDecimal("1500"));

        BigDecimal total = processor.process(order, "paypal", "sms");

        assertThat(total).isEqualByComparingTo("1350.00");
    }

    @Test
    @DisplayName("Basarili isleme repoya kaydeder")
    void successfulProcessPersists() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o4", "c1", new BigDecimal("250"));

        processor.process(order, "credit", "email");

        assertThat(processor.getSaved()).hasSize(1);
        assertThat(processor.getSaved().get(0).getId()).isEqualTo("o4");
    }

    @Test
    @DisplayName("Kredi karti odemesi credit sayacini artirir")
    void creditPaymentIncrementsCounter() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o5", "c1", new BigDecimal("100"));

        processor.process(order, "credit", "email");

        assertThat(processor.getCreditCharged()).isEqualTo(1);
        assertThat(processor.getPaypalCharged()).isZero();
    }

    @Test
    @DisplayName("Paypal odemesi paypal sayacini artirir")
    void paypalPaymentIncrementsCounter() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o6", "c1", new BigDecimal("100"));

        processor.process(order, "paypal", "sms");

        assertThat(processor.getPaypalCharged()).isEqualTo(1);
        assertThat(processor.getCreditCharged()).isZero();
    }

    @Test
    @DisplayName("Email bildirimi email sayacini artirir")
    void emailNotificationIncrementsCounter() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o7", "c1", new BigDecimal("100"));

        processor.process(order, "credit", "email");

        assertThat(processor.getEmailsSent()).isEqualTo(1);
        assertThat(processor.getSmsSent()).isZero();
    }

    @Test
    @DisplayName("SMS bildirimi sms sayacini artirir")
    void smsNotificationIncrementsCounter() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o8", "c1", new BigDecimal("100"));

        processor.process(order, "paypal", "sms");

        assertThat(processor.getSmsSent()).isEqualTo(1);
        assertThat(processor.getEmailsSent()).isZero();
    }

    @Test
    @DisplayName("Null order IllegalArgumentException firlatir")
    void nullOrderThrows() {
        OrderProcessor processor = new OrderProcessor();

        assertThatThrownBy(() -> processor.process(null, "credit", "email"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Negatif tutar IllegalArgumentException firlatir")
    void negativeAmountThrows() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o9", "c1", new BigDecimal("-5"));

        assertThatThrownBy(() -> processor.process(order, "credit", "email"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Bos customerId IllegalArgumentException firlatir")
    void blankCustomerIdThrows() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o10", "  ", new BigDecimal("100"));

        assertThatThrownBy(() -> processor.process(order, "credit", "email"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Desteklenmeyen odeme tipi IllegalArgumentException firlatir")
    void unsupportedPaymentThrows() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o11", "c1", new BigDecimal("100"));

        assertThatThrownBy(() -> processor.process(order, "bitcoin", "email"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Desteklenmeyen bildirim tipi IllegalArgumentException firlatir")
    void unsupportedNotificationThrows() {
        OrderProcessor processor = new OrderProcessor();
        Order order = new Order("o12", "c1", new BigDecimal("100"));

        assertThatThrownBy(() -> processor.process(order, "credit", "carrier-pigeon"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Cok siparis arka arkaya islenir ve hepsi kaydedilir")
    void multipleOrdersAllPersisted() {
        OrderProcessor processor = new OrderProcessor();
        processor.process(new Order("a", "c1", new BigDecimal("100")), "credit", "email");
        processor.process(new Order("b", "c2", new BigDecimal("600")), "paypal", "sms");
        processor.process(new Order("c", "c3", new BigDecimal("1200")), "credit", "sms");

        assertThat(processor.getSaved()).hasSize(3);
        assertThat(processor.getCreditCharged()).isEqualTo(2);
        assertThat(processor.getPaypalCharged()).isEqualTo(1);
        assertThat(processor.getEmailsSent()).isEqualTo(1);
        assertThat(processor.getSmsSent()).isEqualTo(2);
    }
}
