package com.mert.interview.section03_solid.case02_dip_hardcoded_dependencies;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// Bu test TAMAMLANMAMIS iskelet halindedir.
// Refactor sonrasinda EmailSender ve UserRepository arayuzlerini cikarip
// constructor injection sagladiginizda buradaki @Disabled'lari kaldirip
// Mockito ile mock kurup assert ekleyin.
class UserRegistrationServiceUnitTest {

    @Test
    @Disabled("Refactor sonrasi aciniz: arayuzler cikarip constructor injection yapin")
    @DisplayName("Mock repo ve mock email sender ile izole birim testi")
    void registerWithMocks() {
        // TODO: Refactor sonrasi
        // EmailSender emailSender = mock(EmailSender.class);
        // UserRepository repo = mock(UserRepository.class);
        // when(repo.existsByEmail("a@b.com")).thenReturn(false);
        //
        // UserRegistrationService service = new UserRegistrationService(repo, emailSender);
        // service.register("a@b.com", "pw");
        //
        // verify(repo).save(eq("a@b.com"), anyString());
        // verify(emailSender).send(eq("a@b.com"), anyString(), anyString());
        throw new UnsupportedOperationException("TODO: mock'larla implement et");
    }

    @Test
    @Disabled("Refactor sonrasi aciniz: repo.existsByEmail true dondurdugunde duplicate rejection")
    @DisplayName("Zaten kayitli email icin IllegalStateException")
    void registerDuplicateWithMockRepo() {
        // TODO: Mockito mock'u ile duplicate senaryosu
        throw new UnsupportedOperationException("TODO: mock'larla implement et");
    }
}
