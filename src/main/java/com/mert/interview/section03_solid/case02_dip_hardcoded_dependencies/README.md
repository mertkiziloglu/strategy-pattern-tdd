# Case 02 — Hardcoded Dependencies (DIP)

**Problem:** `UserRegistrationService` kendi icinde `new SmtpEmailSender()` ve `new MySqlUserRepository()` olusturuyor. Sonuc: birim testte gercek SMTP/DB iskeleti olmadan bu sinifi izole edemiyoruz. Amac, soyutlamalar cikarip constructor injection yapmak ve mock'larla birim test yazabilmek.

**Imza (degistirmeyin):**
```java
public void register(String email, String password)
```
Ek olarak testlerin gorebilmesi icin `UserRegistrationService` su getter'lari saglamalidir:
```java
public int getRegisteredCount();
public int getEmailsSent();
```

**Kisitlar:**
- Null/bos `email` veya `password` icin `IllegalArgumentException`.
- Ayni email ile iki kere register olursa `IllegalStateException("zaten kayitli")`.
- Parola duz metin olarak SAKLANMAZ; basit bir hash (ornek: SHA-256 hex) kullanilir.
- Kayit basarili ise tam olarak bir welcome email gonderilir.

**Trendyol baglami:** Gercek sistemlerde `UserRegistrationService` testleri CI'da gercek SMTP veya MySQL'e baglanamaz; bu nedenle bagimliliklar soyut arayuzler uzerinden enjekte edilmelidir. DIP uygulandiginda mock kullanarak hizli ve izole testler yazilabilir.

**Ipuclari:**
- DIP ihlali: yuksek seviyeli `UserRegistrationService` dusuk seviyeli `SmtpEmailSender` ve `MySqlUserRepository` concret siniflarina bagli.
- Cozum: `EmailSender` ve `UserRepository` arayuzleri cikarin, `UserRegistrationService` bunlari constructor uzerinden alsin. Default no-arg constructor geriye uyum icin kalmasina izin verilebilir ama tercihen kaldirilip DI'a gecirilmelidir.
- `UserRegistrationServiceIntegrationTest` refactor sonrasi da yesil kalmali (paket icinde gozlemlenebilir fake implementasyonlarla). `UserRegistrationServiceUnitTest` siz refactor edip Mockito ile mock'lari enjekte ettiginizde yesillenecektir.

**Nasil calistirirm:**
```bash
mvn -Dtest=UserRegistrationServiceIntegrationTest test
mvn -Dtest=UserRegistrationServiceUnitTest test
```
