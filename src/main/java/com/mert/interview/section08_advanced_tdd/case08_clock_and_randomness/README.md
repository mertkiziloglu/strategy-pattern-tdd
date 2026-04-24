# Case 08 — Clock & Randomness (Testable Non-Determinism)

**TDD Dersi:** Zaman ve rastgelelik gibi non-deterministic kaynakları **enjekte** et. `Instant.now()` / `UUID.randomUUID()` doğrudan çağırmak testi flaky veya test edilemez yapar; bunun yerine `Clock` ve `Supplier<UUID>` constructor'dan gelir, testte sabitlenir.

## Problem 1 — PromoCodeGenerator

Constructor: `(Clock clock, Supplier<UUID> uuidSupplier)`
Metod:
```java
PromoCode generate(String userId);
```
Davranış:
- `issuedAt = clock.instant()`
- `expiresAt = issuedAt.plus(7 days)`
- `code = "PROMO-" + uuidSupplier.get().toString().substring(0,8).toUpperCase()`

## Problem 2 — SessionTokenService

Constructor: `(Clock clock)`
Metod: `boolean isExpired(Session session)`
Davranış:
- `session.createdAt() + 30 dakika < clock.instant()` ise `true`, aksi halde `false`.

`Session` record: `String id, Instant createdAt`.

## Kötü vs iyi tasarım

**Kötü (test edilemez / flaky):**
```java
public PromoCode generate(String userId) {
    var code = "PROMO-" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
    var now = Instant.now();
    return new PromoCode(code, now, now.plus(Duration.ofDays(7)));
}
```
- `UUID.randomUUID()` → her testte farklı değer → assertion yapmak imkansız.
- `Instant.now()` → `+7d` hesaplamasını test etmek için `isBetween` gibi yaklaşık assertion gerekir; yarın koşunca bile test "doğru" diye geçer ama yanlış değer dönebilir.

**İyi (deterministic):**
```java
Clock fixedClock = Clock.fixed(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC);
Supplier<UUID> fixedUuid = () -> UUID.fromString("12345678-1234-1234-1234-123456789012");
PromoCodeGenerator gen = new PromoCodeGenerator(fixedClock, fixedUuid);

PromoCode code = gen.generate("u1");
assertThat(code.code()).isEqualTo("PROMO-12345678");
assertThat(code.issuedAt()).isEqualTo(Instant.parse("2026-01-01T00:00:00Z"));
assertThat(code.expiresAt()).isEqualTo(Instant.parse("2026-01-08T00:00:00Z"));
```

## Adım adım rehber

1. `PromoCodeGeneratorTest` → `Clock.fixed(...)` ve sabit `Supplier<UUID>` enjekte et. Kod, issuedAt, expiresAt'ı **eşitlik** ile doğrula.
2. `SessionTokenServiceTest` → iki senaryo:
   - session 29 dakika eski → expired **değil**.
   - session 31 dakika eski → expired.
   - "tam 30 dk" sınırı da pinle (exclusive/inclusive seçimini testte belgele).
3. Prod kodda `Clock.systemUTC()` ve `UUID::randomUUID` geçilir; testte sabit.

**İpuçları:**
- `Clock.offset(clock, Duration.ofMinutes(...))` ile "şimdi +X" üretilebilir ama en temizi fixed iki instant yaratıp `clock.instant()` sahte zamanlar döndürmesi.
- Production'da config olarak `@Bean Clock clock() { return Clock.systemUTC(); }` kalıbı yaygın.

**Nasıl çalıştırırım:**
```
mvn -Dtest=PromoCodeGeneratorTest test
mvn -Dtest=SessionTokenServiceTest test
```
