package com.mert.interview.section02_designpatterns.case02_factory;

// TODO: send cagrildiginda lastRecipient ve lastMessage alanlarini guncelleyin.
// type() "email" dondurmelidir.
public class EmailChannel implements NotificationChannel {

    private String lastRecipient;
    private String lastMessage;

    @Override
    public void send(String recipient, String message) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Override
    public String type() {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public String getLastRecipient() {
        return lastRecipient;
    }

    public String getLastMessage() {
        return lastMessage;
    }
}
