package com.mert.strategypatterntdd.handler;

import com.mert.strategypatterntdd.model.PaymentRequest;

public interface PaymentValidationHandler {

    /**
     * @return hata mesajı — istek geçerliyse {@code null}.
     */
    String handle(PaymentRequest request);
}
