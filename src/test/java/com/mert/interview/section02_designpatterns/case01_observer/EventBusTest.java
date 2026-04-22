package com.mert.interview.section02_designpatterns.case01_observer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class EventBusTest {

    private EventBus bus;

    @BeforeEach
    void setUp() {
        bus = new EventBus();
    }

    @Test
    @DisplayName("Tek dinleyici yayinlanan olayi alir")
    void singleListenerReceivesEvent() {
        EmailNotifier email = new EmailNotifier();
        bus.subscribe(OrderCreatedEvent.class, email);

        OrderCreatedEvent event = new OrderCreatedEvent("ORD-1", new BigDecimal("199.90"));
        bus.publish(event);

        assertThat(email.getReceived()).containsExactly(event);
    }

    @Test
    @DisplayName("Coklu dinleyicilerin hepsi olayi alir")
    void multipleListenersAllReceive() {
        EmailNotifier email = new EmailNotifier();
        SmsNotifier sms = new SmsNotifier();
        AnalyticsTracker analytics = new AnalyticsTracker();

        bus.subscribe(OrderCreatedEvent.class, email);
        bus.subscribe(OrderCreatedEvent.class, sms);
        bus.subscribe(OrderCreatedEvent.class, analytics);

        OrderCreatedEvent event = new OrderCreatedEvent("ORD-2", new BigDecimal("50.00"));
        bus.publish(event);

        assertThat(email.getReceived()).containsExactly(event);
        assertThat(sms.getReceived()).containsExactly(event);
        assertThat(analytics.getReceived()).containsExactly(event);
    }

    @Test
    @DisplayName("Baska tipte olay yayinlandiginda yanlis dinleyiciler tetiklenmez")
    void unrelatedTypeDoesNotTriggerListeners() {
        EmailNotifier email = new EmailNotifier();
        bus.subscribe(OrderCreatedEvent.class, email);

        bus.publish("sadece bir string mesaj");

        assertThat(email.getReceived()).isEmpty();
    }

    @Test
    @DisplayName("Abone olma sirasi dogrulugu bozmaz")
    void subscribeOrderDoesNotMatter() {
        AnalyticsTracker analytics = new AnalyticsTracker();
        EmailNotifier email = new EmailNotifier();
        SmsNotifier sms = new SmsNotifier();

        bus.subscribe(OrderCreatedEvent.class, analytics);
        bus.subscribe(OrderCreatedEvent.class, email);
        bus.subscribe(OrderCreatedEvent.class, sms);

        OrderCreatedEvent event = new OrderCreatedEvent("ORD-3", new BigDecimal("10.00"));
        bus.publish(event);

        assertThat(email.getReceived()).hasSize(1);
        assertThat(sms.getReceived()).hasSize(1);
        assertThat(analytics.getReceived()).hasSize(1);
    }
}
