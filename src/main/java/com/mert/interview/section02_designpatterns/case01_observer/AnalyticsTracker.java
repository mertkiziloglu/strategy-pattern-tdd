package com.mert.interview.section02_designpatterns.case01_observer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// TODO: OrderCreatedEvent aldiginda received listesine ekleyin.
public class AnalyticsTracker implements EventListener<OrderCreatedEvent> {

    private final List<OrderCreatedEvent> received = new ArrayList<>();

    @Override
    public void onEvent(OrderCreatedEvent event) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public List<OrderCreatedEvent> getReceived() {
        return Collections.unmodifiableList(received);
    }
}
