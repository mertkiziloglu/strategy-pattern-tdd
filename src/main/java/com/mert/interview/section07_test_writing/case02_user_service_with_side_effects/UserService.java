package com.mert.interview.section07_test_writing.case02_user_service_with_side_effects;

import java.time.Clock;
import java.time.Instant;

public class UserService {

    private final UserRepository userRepository;
    private final EmailSender emailSender;
    private final Clock clock;

    public UserService(UserRepository userRepository, EmailSender emailSender, Clock clock) {
        this.userRepository = userRepository;
        this.emailSender = emailSender;
        this.clock = clock;
    }

    public User register(String email, String rawPassword) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new DuplicateEmailException(email);
        }
        String passwordHash = Integer.toHexString(rawPassword.hashCode());
        Instant createdAt = clock.instant();
        User user = new User(email, passwordHash, createdAt);
        userRepository.save(user);
        emailSender.send(email, "Trendyol'a hos geldiniz",
                "Merhaba, hesabiniz " + createdAt + " tarihinde olusturuldu.");
        return user;
    }
}
