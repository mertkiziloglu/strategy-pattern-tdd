package com.mert.interview.section08_advanced_tdd.case08_clock_and_randomness;

import java.time.Instant;

public record PromoCode(String code, Instant issuedAt, Instant expiresAt) {
}
