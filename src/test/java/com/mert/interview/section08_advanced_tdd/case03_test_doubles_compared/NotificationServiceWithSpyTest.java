package com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared;

import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.AuditLog;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.EmailGateway;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.User;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class NotificationServiceWithSpyTest {

    // NOT: SPY stili. Gercek bir davranisi SARAR; davranis devam eder ama
    // cagrilari say/kaydet. Ornegin gercek audit'i bozmadan "kac kez cagrildi" sor.

    static class RealishAuditLog implements AuditLog {
        private final List<String> events = new ArrayList<>();
        @Override
        public void record(String event) {
            events.add(event);
        }
        public List<String> events() {
            return List.copyOf(events);
        }
    }

    // TODO: Implement SpyAuditLog that WRAPS a RealishAuditLog delegate.
    // Her record cagrisinda: (1) delegate'e yonlendir, (2) callCount arttir, (3) argumani ayri listede tut.
    static class SpyAuditLog implements AuditLog {
        private final RealishAuditLog delegate;
        private int callCount = 0;
        private final List<String> observedArgs = new ArrayList<>();

        public SpyAuditLog(RealishAuditLog delegate) {
            this.delegate = delegate;
        }

        @Override
        public void record(String event) {
            throw new UnsupportedOperationException("TODO: delegate'e ilet + say + kaydet");
        }

        public int callCount() { return callCount; }
        public List<String> observedArgs() { return List.copyOf(observedArgs); }
        public RealishAuditLog delegate() { return delegate; }
    }

    // Basit stub UserRepository — bu testin konusu Spy, bu yuzden repo onemsiz
    static class FixedUserRepository implements UserRepository {
        private final Optional<User> fixed;
        FixedUserRepository(Optional<User> fixed) { this.fixed = fixed; }
        @Override public Optional<User> findById(String id) { return fixed; }
    }

    // No-op email gateway — spy testi icin email'in kendisi onemsiz
    static class NoopEmailGateway implements EmailGateway {
        @Override public void send(String to, String subject, String body) { /* no-op */ }
    }

    @Test
    @DisplayName("spy: gercek audit davranisi korunur VE cagri sayisi/argumani dogrulanir")
    void spyPreservesBehaviorAndRecordsCall() {
        // TODO: RealishAuditLog real = new RealishAuditLog();
        //       SpyAuditLog spy = new SpyAuditLog(real);
        //       sendPromo -> spy.callCount()==1, spy.observedArgs() "SENT_PROMO:..." icerir,
        //       real.events() da ayni seyi icerir (davranis korundu).
        throw new UnsupportedOperationException("TODO: implement");
    }
}
