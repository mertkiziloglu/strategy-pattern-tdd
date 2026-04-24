package com.mert.interview.section07_test_writing.case02_user_service_with_side_effects;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;

class UserServiceTest {

    // TODO: Mockito kurulumu
    // @ExtendWith(MockitoExtension.class)
    // @Mock UserRepository userRepository;
    // @Mock EmailSender emailSender;
    // Clock clock = Clock.fixed(Instant.parse("2026-04-22T09:00:00Z"), ZoneOffset.UTC);
    // UserService userService = new UserService(userRepository, emailSender, clock);

    @Test
    @DisplayName("Mutlu yol: kullanici kaydedilir ve e-posta gonderilir")
    void happyPath_savesUserAndSendsEmail() {
        /*
         * TODO:
         * 1) when(userRepository.findByEmail("ali@trendyol.com")).thenReturn(Optional.empty());
         * 2) userService.register("ali@trendyol.com", "sifre123");
         * 3) ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
         *    verify(userRepository).save(userCaptor.capture());
         *    assertThat(userCaptor.getValue().email()).isEqualTo("ali@trendyol.com");
         *    assertThat(userCaptor.getValue().createdAt()).isEqualTo(Instant.parse("2026-04-22T09:00:00Z"));
         * 4) verify(emailSender).send(eq("ali@trendyol.com"), anyString(), anyString());
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("register donen User dogru alanlarla doner")
    void happyPath_returnsSavedUser() {
        /*
         * TODO:
         * 1) findByEmail bos Optional dondursun.
         * 2) User result = userService.register("ayse@trendyol.com", "abc");
         * 3) assertThat(result.email()).isEqualTo("ayse@trendyol.com");
         * 4) assertThat(result.createdAt()).isEqualTo(Instant.parse("2026-04-22T09:00:00Z"));
         * 5) assertThat(result.passwordHash()).isNotEqualTo("abc");
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("Mukerrer e-posta: exception firlatilir, save ve send cagrilmaz")
    void duplicateEmail_throwsAndDoesNotSaveOrSendEmail() {
        /*
         * TODO:
         * 1) User existing = new User("ali@trendyol.com", "x", Instant.parse("2024-01-01T00:00:00Z"));
         * 2) when(userRepository.findByEmail("ali@trendyol.com")).thenReturn(Optional.of(existing));
         * 3) assertThatThrownBy(() -> userService.register("ali@trendyol.com", "abc"))
         *      .isInstanceOf(DuplicateEmailException.class);
         * 4) verify(userRepository, never()).save(any());
         * 5) verifyNoInteractions(emailSender);
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("Cagrim sirasi: findByEmail -> save -> send")
    void interactionsOrder_findThenSaveThenSend() {
        /*
         * TODO:
         * 1) when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
         * 2) userService.register("ali@trendyol.com", "abc");
         * 3) InOrder inOrder = inOrder(userRepository, emailSender);
         *    inOrder.verify(userRepository).findByEmail("ali@trendyol.com");
         *    inOrder.verify(userRepository).save(any());
         *    inOrder.verify(emailSender).send(eq("ali@trendyol.com"), anyString(), anyString());
         */
        fail("not implemented");
    }

    @Test
    @DisplayName("Sifre hashlenmis olarak kaydedilir, duz metin degil")
    void passwordIsHashedNotPlain() {
        /*
         * TODO:
         * 1) findByEmail bos Optional dondursun.
         * 2) userService.register("ali@trendyol.com", "supersecret");
         * 3) ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
         *    verify(userRepository).save(captor.capture());
         *    assertThat(captor.getValue().passwordHash()).isNotEqualTo("supersecret");
         *    assertThat(captor.getValue().passwordHash()).isNotBlank();
         */
        fail("not implemented");
    }
}
