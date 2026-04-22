package com.mert.interview.section07_test_writing.case02_user_service_with_side_effects;

public interface EmailSender {

    void send(String to, String subject, String body);
}
