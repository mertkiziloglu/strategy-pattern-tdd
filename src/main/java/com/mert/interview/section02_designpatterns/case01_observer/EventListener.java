package com.mert.interview.section02_designpatterns.case01_observer;

public interface EventListener<E> {

    void onEvent(E event);
}
