package com.mert.strategypatterntdd.model;

import java.math.BigDecimal;

public record PaymentRequest(String type, BigDecimal amount) {
}
