package com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared;

import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.AuditLog;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.EmailGateway;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.NotificationService;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.User;
import com.mert.interview.section08_advanced_tdd.case03_test_doubles_compared.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NotificationServiceWithMockTest {

    @Mock
    UserRepository userRepository;

    @Mock
    EmailGateway emailGateway;

    @Mock
    AuditLog auditLog;

    // NOT: Bu dosya Mockito @Mock stili. when().thenReturn() ile stub,
    // verify() ile etkileşim doğrulaması. Davranış degil, etkileşim onemli.

    @Test
    @DisplayName("abone kullanici: email gateway cagrilir ve audit log yazilir (verify ile)")
    void sendsEmail_andRecordsAudit_whenUserSubscribed() {
        // TODO: when(userRepository.findById("u1")).thenReturn(Optional.of(new User("u1","a@b.com",true)));
        //       service.sendPromo("u1","PROMO10");
        //       verify(emailGateway).send("a@b.com","Promo","Use code PROMO10");
        //       verify(auditLog).record("SENT_PROMO:u1:PROMO10");
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("abone olmayan kullanici: email GONDERILMEZ, audit SKIPPED yazar")
    void skipsEmail_whenUserUnsubscribed() {
        // TODO: verifyNoInteractions(emailGateway); verify(auditLog).record("SKIPPED_UNSUBSCRIBED:u2");
        throw new UnsupportedOperationException("TODO: implement");
    }

    @Test
    @DisplayName("kullanici yok: IllegalArgumentException, email/audit dokunulmaz")
    void throws_whenUserNotFound() {
        // TODO: assertThatThrownBy(...).isInstanceOf(IllegalArgumentException.class);
        //       verifyNoInteractions(emailGateway, auditLog);
        throw new UnsupportedOperationException("TODO: implement");
    }
}
