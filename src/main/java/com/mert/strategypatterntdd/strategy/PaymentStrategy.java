package com.mert.strategypatterntdd.strategy;

import java.math.BigDecimal;

public interface PaymentStrategy {

    String getType();

    String pay(BigDecimal amount);
}
