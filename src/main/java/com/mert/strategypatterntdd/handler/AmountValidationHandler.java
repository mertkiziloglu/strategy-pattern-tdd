package com.mert.strategypatterntdd.handler;

import java.math.BigDecimal;

import com.mert.strategypatterntdd.model.PaymentRequest;

public class AmountValidationHandler implements PaymentValidationHandler {

    @Override
    public String handle(PaymentRequest request) {
        if (request.amount().compareTo(BigDecimal.ZERO) <= 0) {
            return "Amount must be positive";
        }
        return null;
    }
}
