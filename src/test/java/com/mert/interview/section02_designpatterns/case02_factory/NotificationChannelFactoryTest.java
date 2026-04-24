package com.mert.interview.section02_designpatterns.case02_factory;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NotificationChannelFactoryTest {

    private final NotificationChannelFactory factory = new NotificationChannelFactory();

    @Test
    @DisplayName("email tipi icin EmailChannel doner")
    void createsEmailChannel() {
        NotificationChannel channel = factory.create("email");

        assertThat(channel).isInstanceOf(EmailChannel.class);
        assertThat(channel.type()).isEqualTo("email");
    }

    @Test
    @DisplayName("sms tipi icin SmsChannel doner")
    void createsSmsChannel() {
        NotificationChannel channel = factory.create("sms");

        assertThat(channel).isInstanceOf(SmsChannel.class);
        assertThat(channel.type()).isEqualTo("sms");
    }

    @Test
    @DisplayName("push tipi icin PushChannel doner")
    void createsPushChannel() {
        NotificationChannel channel = factory.create("push");

        assertThat(channel).isInstanceOf(PushChannel.class);
        assertThat(channel.type()).isEqualTo("push");
    }

    @Test
    @DisplayName("Bilinmeyen tip icin IllegalArgumentException firlatir")
    void unknownTypeThrows() {
        assertThatThrownBy(() -> factory.create("telegram"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("telegram");
    }

    @Test
    @DisplayName("send end-to-end calisir: kanala son gonderilen kayit edilir")
    void sendEndToEnd() {
        EmailChannel channel = (EmailChannel) factory.create("email");

        channel.send("musteri@trendyol.com", "Siparisiniz hazirlaniyor");

        assertThat(channel.getLastRecipient()).isEqualTo("musteri@trendyol.com");
        assertThat(channel.getLastMessage()).isEqualTo("Siparisiniz hazirlaniyor");
    }
}
