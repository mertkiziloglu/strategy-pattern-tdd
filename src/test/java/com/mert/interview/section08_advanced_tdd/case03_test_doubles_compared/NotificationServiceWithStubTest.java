package com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared;

import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.AuditLog;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.EmailGateway;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.User;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

class NotificationServiceWithStubTest {

    // NOT: Bu dosya elle-yazilmis STUB stili. Sabit cevaplar, DOGRULAMA YOK.
    // Mockito kullanma. Sadece "bu input geldiginde canned cevap" fikri.

    // TODO: Implement StubUserRepository - returns a fixed Optional based on constructor arg
    static class StubUserRepository implements UserRepository {
        // TODO: constructor taking Optional<User> and storing it, returning it from findById
        @Override
        public Optional<User> findById(String id) {
            throw new UnsupportedOperationException("TODO: implement stub");
        }
    }

    // TODO: Implement StubEmailGateway - no-op (kabul eder, hicbir sey yapmaz, hatirlamaz)
    static class StubEmailGateway implements EmailGateway {
        @Override
        public void send(String to, String subject, String body) {
            throw new UnsupportedOperationException("TODO: implement stub (can be a no-op)");
        }
    }

    // TODO: Implement StubAuditLog - no-op
    static class StubAuditLog implements AuditLog {
        @Override
        public void record(String event) {
            throw new UnsupportedOperationException("TODO: implement stub (can be a no-op)");
        }
    }

    @Test
    @DisplayName("stub'larla: abone kullanici servisi patlatmadan bitirir")
    void subscribedUser_completesWithoutError() {
        // TODO: yeni NotificationService, stub dependencies, sendPromo cagir.
        // Dogrulama YOK; sadece "happy path exception atmadi" fikri.
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("stub'larla: kullanici yoksa IllegalArgumentException")
    void missingUser_throws() {
        // TODO: StubUserRepository(Optional.empty()), assertThatThrownBy(...)
        throw new UnsupportedOperationException("TODO: implement");
    }
}
