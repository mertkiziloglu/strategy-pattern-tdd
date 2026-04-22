package com.mert.interview.section02_designpatterns.case02_factory;

// TODO: "email", "sms", "push" string tipine gore uygun NotificationChannel orneklemesi dondurun.
// Bilinmeyen tip icin IllegalArgumentException firlatilmalidir.
public class NotificationChannelFactory {

    public NotificationChannel create(String type) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
