package com.mert.interview.section02_designpatterns.case02_factory;

public interface NotificationChannel {

    void send(String recipient, String message);

    String type();
}
