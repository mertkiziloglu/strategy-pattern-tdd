package com.mert.interview.section03_solid.case02_dip_hardcoded_dependencies;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// Bu test concrete bagimliliklari in-memory implementasyonlar uzerinden gozlemler.
// Refactor sonrasi servis baska constructor'a sahip olsa bile default constructor
// korundugu surece veya bu concret'lerin enjekte edilebildigi bir yol birakildigi surece yesil kalmalidir.
class UserRegistrationServiceIntegrationTest {

    @BeforeEach
    void reset() {
        MySqlUserRepository.clear();
        SmtpEmailSender.inMemorySent = 0;
    }

    @Test
    @DisplayName("Basarili kayit: kullanici repoya yazilir ve hos geldin maili gider")
    void successfulRegistration() {
        UserRegistrationService service = new UserRegistrationService();

        service.register("ahmet@example.com", "Parola123!");

        assertThat(service.getRegisteredCount()).isEqualTo(1);
        assertThat(service.getEmailsSent()).isEqualTo(1);
        assertThat(MySqlUserRepository.inMemoryDb).containsKey("ahmet@example.com");
        assertThat(SmtpEmailSender.inMemorySent).isEqualTo(1);
    }

    @Test
    @DisplayName("Parola duz metin olarak saklanmaz, hash'lenir")
    void passwordIsHashed() {
        UserRegistrationService service = new UserRegistrationService();

        service.register("mert@example.com", "Parola123!");

        String stored = MySqlUserRepository.inMemoryDb.get("mert@example.com");
        assertThat(stored).isNotEqualTo("Parola123!");
        assertThat(stored).hasSize(64);
    }

    @Test
    @DisplayName("Ayni email iki defa kayit olamaz")
    void duplicateRegistrationRejected() {
        UserRegistrationService service = new UserRegistrationService();
        service.register("dup@example.com", "xx");

        assertThatThrownBy(() -> service.register("dup@example.com", "yy"))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    @DisplayName("Bos email IllegalArgumentException")
    void blankEmailThrows() {
        UserRegistrationService service = new UserRegistrationService();
        assertThatThrownBy(() -> service.register("  ", "p"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Bos parola IllegalArgumentException")
    void blankPasswordThrows() {
        UserRegistrationService service = new UserRegistrationService();
        assertThatThrownBy(() -> service.register("a@b.com", ""))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
