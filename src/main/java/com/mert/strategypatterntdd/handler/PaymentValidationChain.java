package com.mert.strategypatterntdd.handler;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import com.mert.strategypatterntdd.model.PaymentRequest;

public class PaymentValidationChain {

    private final List<PaymentValidationHandler> handlers;

    public PaymentValidationChain(List<PaymentValidationHandler> handlers) {
        this.handlers = List.copyOf(handlers);
    }

    public Optional<String> firstError(PaymentRequest request) {
        return handlers.stream()
                .map(handler -> handler.handle(request))
                .filter(Objects::nonNull)
                .findFirst();
    }
}
