package com.mert.interview.section07_test_writing.case02_user_service_with_side_effects;

import java.time.Instant;

public record User(String email, String passwordHash, Instant createdAt) {
}
