package com.mert.interview.section08_advanced_tdd.case08_clock_and_randomness;

import java.time.Clock;
import java.util.UUID;
import java.util.function.Supplier;

public class PromoCodeGenerator {

    private final Clock clock;
    private final Supplier<UUID> uuidSupplier;

    public PromoCodeGenerator(Clock clock, Supplier<UUID> uuidSupplier) {
        this.clock = clock;
        this.uuidSupplier = uuidSupplier;
    }

    public PromoCode generate(String userId) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
