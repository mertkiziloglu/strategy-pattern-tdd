package com.mert.interview.section08_advanced_tdd.case08_clock_and_randomness;

import com.mert.interview.section08_advanced_tdd.case08_clock_and_randomness.Session;
import com.mert.interview.section08_advanced_tdd.case08_clock_and_randomness.SessionTokenService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;

class SessionTokenServiceTest {

    private static final Instant NOW = Instant.parse("2026-01-01T12:00:00Z");

    private final Clock fixedClock = Clock.fixed(NOW, ZoneOffset.UTC);
    private final SessionTokenService service = new SessionTokenService(fixedClock);

    @Test
    @DisplayName("29 dakika eski session expired DEGIL")
    void sessionYoungerThan30Min_notExpired() {
        // TODO: Session s = new Session("s1", NOW.minus(Duration.ofMinutes(29)));
        //       assertThat(service.isExpired(s)).isFalse();
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("31 dakika eski session expired")
    void sessionOlderThan30Min_isExpired() {
        // TODO: Session s = new Session("s1", NOW.minus(Duration.ofMinutes(31)));
        //       assertThat(service.isExpired(s)).isTrue();
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("tam 30 dakika sinirinda davranis pinlenir (spec: strict >30 expired)")
    void exactlyAt30Min_boundaryBehavior() {
        // TODO: Session s = new Session("s1", NOW.minus(Duration.ofMinutes(30)));
        //       assertThat(service.isExpired(s)).isFalse(); // 30 dk *dahil* olanlar expired degil
        throw new UnsupportedOperationException("TODO: implement");
    }
}
