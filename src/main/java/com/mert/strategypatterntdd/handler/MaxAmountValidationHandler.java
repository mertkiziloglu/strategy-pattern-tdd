package com.mert.strategypatterntdd.handler;

import java.math.BigDecimal;

import com.mert.strategypatterntdd.model.PaymentRequest;

public class MaxAmountValidationHandler implements PaymentValidationHandler {

    private final BigDecimal limit;

    public MaxAmountValidationHandler(BigDecimal limit) {
        this.limit = limit;
    }

    @Override
    public String handle(PaymentRequest request) {
        if (request.amount().compareTo(limit) > 0) {
            return "Amount exceeds limit: " + limit.toPlainString();
        }
        return null;
    }
}
