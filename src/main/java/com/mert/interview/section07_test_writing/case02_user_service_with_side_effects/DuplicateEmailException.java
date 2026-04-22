package com.mert.interview.section07_test_writing.case02_user_service_with_side_effects;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String email) {
        super("Bu e-posta zaten kayitli: " + email);
    }
}
