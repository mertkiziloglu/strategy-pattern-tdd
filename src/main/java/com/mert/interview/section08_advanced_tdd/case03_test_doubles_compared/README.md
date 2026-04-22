# Case 03 — Test Doubles Compared (Mock vs Stub vs Fake vs Spy)

**TDD Dersi:** Test doubles çeşitleri. Her birinin amacı farklıdır; doğru türü seçmek testin okunabilirliğini ve bakımını etkiler.

**Problem:** `NotificationService` tamamen yazılmış halde (starter kod IMPLEMENTE EDİLMİŞ). Davranış:
- Kullanıcı yoksa → `IllegalArgumentException`.
- Kullanıcı abone değilse → email gönderme, audit log'a `SKIPPED_UNSUBSCRIBED:<id>` yaz.
- Aksi halde → email gönder + audit log'a `SENT_PROMO:<id>:<code>` yaz.

Görevin: Aynı 3 davranışı DÖRT farklı test double stiliyle doğrulamak.

**İmza:**
```java
new NotificationService(UserRepository, EmailGateway, AuditLog);
void sendPromo(String userId, String promoCode);
```

## Test Double Matrisi

| Tür   | Davranış var mı?          | Durum tutar mı? | Etkileşimi doğrular mı? | Kütüphane kullanır mı?   | Ne zaman kullanılır?                                |
|-------|---------------------------|-----------------|--------------------------|---------------------------|------------------------------------------------------|
| Mock  | Hayır (davranış programlanır) | Hayır         | **EVET** (verify)        | Evet (Mockito)            | Etkileşimin kendisi testin konusuysa                 |
| Stub  | Sabit cevaplar             | Hayır           | Hayır                    | Hayır (elle yazılır)      | Sadece "bu input geldiğinde şu cevap dönsün" yeterli |
| Fake  | Basitleştirilmiş gerçek davranış | Evet     | Hayır (ama state sorgulanır) | Hayır                 | InMemoryRepo gibi; birden çok testte davranış gerekli|
| Spy   | Gerçek nesneyi sarar, gözlemler | Evet (kısmen) | **EVET** (çağrı sayar)  | Hayır / Mockito-spy       | Gerçek davranışı bozmadan gözlem gerekiyorsa         |

## Yapılacaklar

1. `NotificationServiceWithMockTest` → `@Mock UserRepository`, `@Mock EmailGateway`, `@Mock AuditLog`. `when().thenReturn()` ile stub'la, `verify()` ile etkileşimi doğrula.
2. `NotificationServiceWithStubTest` → `StubUserRepository` ve `StubEmailGateway` sınıflarını elle yaz. Sabit cevaplar dön, doğrulama yok — sadece "happy path çalışıyor" fikri.
3. `NotificationServiceWithFakeTest` → `FakeUserRepository` `HashMap<String, User>` ile, `FakeEmailGateway` gönderilen mailleri `List<SentEmail>` içinde tutar. Test sonunda Fake'in iç durumunu sorgula.
4. `NotificationServiceWithSpyTest` → `SpyAuditLog` gerçek (no-op da olabilir) `AuditLog`'u sarar; her çağrıyı sayar ve kaydeder. Davranış bozulmaz, gözlem sağlanır.

**İpuçları:**
- Mockito-only yaklaşımı kolay olsa da her zaman en okunabilir test olmayabilir. Karmaşık repository'ler için Fake daha temiz olabilir.
- Spy, **davranışı korumak** gerektiğinde mock'a alternatiftir.
- Stub ve Fake arasındaki sınır bulanık; Fake "çalışan basit versiyon"dur, Stub sadece "bu girişe şu cevap".

**Nasıl çalıştırırım:**
```
mvn -Dtest=NotificationServiceWith*Test test
```
