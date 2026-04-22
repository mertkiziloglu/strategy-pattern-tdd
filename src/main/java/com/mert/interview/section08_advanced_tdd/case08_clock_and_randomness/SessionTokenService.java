package com.mert.interview.section08_advanced_tdd.case08_clock_and_randomness;

import java.time.Clock;

public class SessionTokenService {

    private final Clock clock;

    public SessionTokenService(Clock clock) {
        this.clock = clock;
    }

    public boolean isExpired(Session session) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
