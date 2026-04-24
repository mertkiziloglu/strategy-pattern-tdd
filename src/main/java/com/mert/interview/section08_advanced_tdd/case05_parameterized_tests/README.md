# Case 05 — Parameterized Tests

**TDD Dersi:** JUnit 5 parametreli testler: `@CsvSource`, `@MethodSource`, `@EnumSource`. Aynı kuralı 20 kez copy-paste etmek yerine veri tablolarıyla test et.

**Problem:** `PasswordStrengthEvaluator.evaluate(String)` → `Strength { WEAK, MEDIUM, STRONG, VERY_STRONG }`.

## Kural seti

Puan (0'dan başlar):
- Uzunluk ≥ 8 → +1
- Uzunluk ≥ 12 → +1 (toplam 2)
- Küçük harf içerir → +1
- Büyük harf içerir → +1
- Rakam içerir → +1
- Özel karakter (`!@#$%^&*()-_+=`) içerir → +1

Eşleme:
- 0-1 puan → `WEAK`
- 2-3 puan → `MEDIUM`
- 4-5 puan → `STRONG`
- 6+ puan → `VERY_STRONG`

`null` veya boş string → `WEAK`.

**İmza:**
```java
Strength evaluate(String password);
```

## Kaynak tiplerini ne zaman kullan?

| Kaynak          | Kullanım zamanı                                                   |
|-----------------|-------------------------------------------------------------------|
| `@CsvSource`    | Küçük, inline, literal değerlerle kısa tablo                     |
| `@CsvFileSource`| Büyük dataset CSV dosyasında                                      |
| `@ValueSource`  | Tek parametre, birkaç değer                                       |
| `@MethodSource` | Karmaşık argümanlar (objeler, nested listeler)                    |
| `@EnumSource`   | Enum'un tüm değerleri üzerinde dolaş                              |

## Adım adım rehber

1. `evaluateReturnsExpectedStrength_csv` metodunu `@CsvSource` ile yaz: 6-8 satır `"password, EXPECTED"`.
2. `evaluateHandlesComplexCases_methodSource` metodunu `@MethodSource` ile yaz: `Stream<Arguments>` dönen statik metot (örn `null`, `""`, Türkçe karakter, uzun sentence passphrase).
3. `everyStrengthHasRepresentativeExample_enumSource` metodunu `@EnumSource(Strength.class)` ile yaz: her enum değeri için bir örnek parola haritala (Map ya da switch); o paroladan evaluate edip enum eşleşsin.
4. `evaluate` metodunu testleri yeşile çevirene kadar implemente et.

**İpuçları:**
- `@MethodSource` kaynak metodu `static` ve `Stream<Arguments>` (veya benzeri) dönmelidir.
- AssertJ: `assertThat(actual).isEqualTo(expected)`.
- CSV satırları tırnaklı string desteği için `textBlock` da kullanılabilir.

**Nasıl çalıştırırım:**
```
mvn -Dtest=PasswordStrengthEvaluatorTest test
```
