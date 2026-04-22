package com.mert.interview.section02_designpatterns.case01_observer;

import java.math.BigDecimal;

public record OrderCreatedEvent(String orderId, BigDecimal amount) {
}
