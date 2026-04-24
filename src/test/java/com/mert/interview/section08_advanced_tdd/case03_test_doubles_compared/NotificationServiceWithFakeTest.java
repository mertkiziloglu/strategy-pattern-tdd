package com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared;

import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.AuditLog;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.EmailGateway;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.User;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

class NotificationServiceWithFakeTest {

    // NOT: FAKE stili. Gercek gibi davranan basitlestirilmis implementasyon.
    // InMemoryRepo, in-memory mail box vs. State tutulur ve sorgulanir.

    // TODO: Implement FakeUserRepository backed by HashMap<String, User>
    static class FakeUserRepository implements UserRepository {
        private final Map<String, User> users = new HashMap<>();

        public FakeUserRepository save(User user) {
            throw new UnsupportedOperationException("TODO: implement save (user ekle)");
        }

        @Override
        public Optional<User> findById(String id) {
            throw new UnsupportedOperationException("TODO: implement findById (map'ten oku)");
        }
    }

    record SentEmail(String to, String subject, String body) {}

    // TODO: Implement FakeEmailGateway that records every send into a List<SentEmail>
    static class FakeEmailGateway implements EmailGateway {
        private final List<SentEmail> sent = new ArrayList<>();

        @Override
        public void send(String to, String subject, String body) {
            throw new UnsupportedOperationException("TODO: implement: listeye ekle");
        }

        public List<SentEmail> sentEmails() {
            return List.copyOf(sent);
        }
    }

    // TODO: Implement FakeAuditLog that stores events in a List<String>
    static class FakeAuditLog implements AuditLog {
        private final List<String> events = new ArrayList<>();

        @Override
        public void record(String event) {
            throw new UnsupportedOperationException("TODO: implement: listeye ekle");
        }

        public List<String> events() {
            return List.copyOf(events);
        }
    }

    @Test
    @DisplayName("fake repo/mail ile: abone kullanici'ya mail gider ve audit'te kayit olur")
    void subscribedUser_endsUpInFakeMailbox_andAuditList() {
        // TODO: FakeUserRepository().save(new User("u1","a@b.com",true));
        //       sendPromo -> FakeEmailGateway.sentEmails() icinde (to="a@b.com", ...) beklenir,
        //       FakeAuditLog.events() icinde "SENT_PROMO:u1:..." beklenir.
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("fake repo/mail ile: abone degilse mailbox BOS kalir, audit'te SKIPPED yazar")
    void unsubscribedUser_mailboxStaysEmpty() {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
