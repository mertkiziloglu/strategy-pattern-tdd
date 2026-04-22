# Section 08 — Advanced TDD

Bu bölüm TDD'yi bir üst seviyeye taşır. Her case tek bir TDD **dersi** üzerine odaklanır; feature sadece o dersi öğretmek için bahanedir. Case başlıklarını akıldan değil, dersten öğren.

## Önerilen sıra

1. **case01_red_green_refactor_fizzbuzz** — Red → Green → Refactor disiplini. En küçük kod.
2. **case02_triangulation** — Hardcoded değerle başla, ikinci testle genelleme yap.
3. **case05_parameterized_tests** — `@CsvSource`, `@MethodSource`, `@EnumSource` ile veri-tabanlı testler.
4. **case03_test_doubles_compared** — Mock / Stub / Fake / Spy. Aynı servisi 4 farklı stille test et.
5. **case04_test_data_builder** — Karmaşık fixture'ları okunabilir yap (`anOrder().withTwoItems().build()`).
6. **case08_clock_and_randomness** — `Clock` ve `Supplier<UUID>` enjekte ederek non-determinism'i testle.
7. **case06_characterization_tests** — Legacy kodun davranışını pinle, sonra güvenle refactor et.
8. **case07_outside_in_tdd** — London School. Controller → Service → Engine, her katmanda bir sonrakini mock'la.

## Her case'in öğrettiği ders (tek cümle)

| Case | Ders |
|------|------|
| 01 | Kırmızı gör → yeşile geçecek EN KÜÇÜK kodu yaz → refactor. Sırayı bozma. |
| 02 | Tek bir testle genelleme yapma; ikinci bir kırmızı test genellemeye zorlar. |
| 03 | Test double türleri farklı amaçlar taşır; hepsi Mockito değildir. |
| 04 | Test verisi inşası da bir pattern'dir: Builder + Object Mother. |
| 05 | Parametreli testler aynı kuralı tekrar etmez; veriyi ayırır. |
| 06 | Legacy davranışı önce **pinle**, sonra refactor et (golden master). |
| 07 | Outside-In: dışardan başla, her katmanda bir sonrakini mock'la. |
| 08 | Zaman / rastgelelik **enjekte** edilir; çağırılmaz. |

## Ortak kurallar

- Paket kökü: `com.mert.interview.section08_advanced_tdd.case0N_short_name`
- Paradan söz ediliyorsa: `BigDecimal`. Zaman: `Instant`, saat: `Clock`.
- Testler: JUnit 5 + AssertJ + Mockito (Spring Boot starter-test ile gelir).
- Türkçe yalnızca README ve `@DisplayName` içinde.

## Tüm testleri bir arada çalıştırmak

```
mvn -Dtest='com.mert.interview.section08_advanced_tdd.**' test
```

veya paket bazında:

```
mvn -Dtest=FizzBuzzTest test
mvn -Dtest=DiscountTest test
mvn -Dtest=PasswordStrengthEvaluatorTest test
mvn -Dtest='NotificationServiceWith*Test' test
mvn -Dtest=OrderTestDataBuilderTest test
mvn -Dtest=PromoCodeGeneratorTest,SessionTokenServiceTest test
mvn -Dtest=LegacyShippingCalculatorCharacterizationTest test
mvn -Dtest='Recommendation*Test' test
```
