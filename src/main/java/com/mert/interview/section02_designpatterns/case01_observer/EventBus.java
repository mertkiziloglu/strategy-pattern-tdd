package com.mert.interview.section02_designpatterns.case01_observer;

// TODO: Tip bazli subscribe/publish destekleyen bir event bus uygulayin.
// publish cagrildiginda sadece ilgili tipe abone olan dinleyiciler tetiklenmelidir.
public class EventBus {

    public <E> void subscribe(Class<E> eventType, EventListener<E> listener) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public <E> void publish(E event) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
