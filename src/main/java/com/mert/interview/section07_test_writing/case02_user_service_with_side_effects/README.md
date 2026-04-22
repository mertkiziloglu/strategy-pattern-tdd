# Case 02 — UserService Yan Etki Testleri

**Problem:** `UserService.register` islemi uc baglantili islem yapar: repository'den ayni e-posta var mi diye sorar, yoksa kaydeder, sonra hos geldin e-postasi gonderir. Bu bagimliliklarin `Mock` oldugu bir birim testinde hem dogru sonucu hem dogru yan etkileri (kaydin gerceklesmesi, e-postanin atilmasi, ayri bir exception'da yan etki yapilmamasi) dogrulamak isteriz. Zaman `Clock` ile sabitlendigi icin olusturulma tarihi deterministik test edilir.

**Imza (verili, degismeyecek):**
```java
public UserService(UserRepository userRepository, EmailSender emailSender, Clock clock)
public User register(String email, String rawPassword)
```

**Kurallar — her `@Test` metodu sunlari dogrulamalidir:**
- `happyPath_savesUserAndSendsEmail` — yeni kullanici durumunda `UserRepository.save` dogru `User` ile cagrilir (email, passwordHash, createdAt), `EmailSender.send` dogru alicıya cagrilir. `Clock.fixed` ile olusan `Instant` beklenir.
- `happyPath_returnsSavedUser` — `register` donen `User` nesnesinin alanlari beklenen degerlerle eslesir.
- `duplicateEmail_throwsAndDoesNotSaveOrSendEmail` — `findByEmail` dolu bir `Optional` donerse `DuplicateEmailException` firlatilir, `save` ve `send` hic cagrilmaz (`verifyNoInteractions` veya `verify(..., never())`).
- `interactionsOrder_findThenSaveThenSend` — `InOrder` ile cagrim sirasinin findByEmail -> save -> send oldugunu dogrulayin.
- `passwordIsHashedNotPlain` — kaydedilen `User.passwordHash`in ham sifre ile ayni olmadigi dogrulanir (captor ile alinir).

**Trendyol baglami:** Uye olma akisinda veritabani yazma ve e-posta/SMS gonderme gibi yan etkiler vardir. Testte bu bagimliliklar sahteleme, yan etkilerin dogru sirada ve dogru veriyle gerceklestigi dogrulanir.

**Ipuclari:**
- `Clock.fixed(Instant.parse("2026-04-22T09:00:00Z"), ZoneOffset.UTC)` deterministik zaman saglar.
- `ArgumentCaptor<User>` ile save'e giden User yakalayip alanlari ayri ayri asserte edin.
- `InOrder inOrder = inOrder(userRepository, emailSender);` + `inOrder.verify(...)` zincir dogrulamasi icin sik kullanilan bir patterndir.

**Nasil calistiririm:**
```bash
mvn -Dtest=UserServiceTest test
```
