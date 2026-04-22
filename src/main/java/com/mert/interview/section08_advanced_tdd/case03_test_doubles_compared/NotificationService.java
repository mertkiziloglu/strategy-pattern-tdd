package com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared;

import java.util.Optional;

public class NotificationService {

    private final UserRepository userRepository;
    private final EmailGateway emailGateway;
    private final AuditLog auditLog;

    public NotificationService(UserRepository userRepository, EmailGateway emailGateway, AuditLog auditLog) {
        this.userRepository = userRepository;
        this.emailGateway = emailGateway;
        this.auditLog = auditLog;
    }

    public void sendPromo(String userId, String promoCode) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("User not found: " + userId);
        }

        User user = userOpt.get();
        if (!user.subscribed()) {
            auditLog.record("SKIPPED_UNSUBSCRIBED:" + userId);
            return;
        }

        emailGateway.send(user.email(), "Promo", "Use code " + promoCode);
        auditLog.record("SENT_PROMO:" + userId + ":" + promoCode);
    }
}
