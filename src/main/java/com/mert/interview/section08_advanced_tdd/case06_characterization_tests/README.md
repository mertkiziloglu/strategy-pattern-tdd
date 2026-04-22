# Case 06 — Characterization Tests (Golden Master)

**TDD Dersi:** Legacy kodu refactor etmeden **önce** mevcut davranışı testlerle sabitle (pin). "Doğru mu?" sorusunu bir kenara bırak — ne yapıyorsa ONU spec kabul et. Testler yeşil kalırsa refactor güvenli.

**Problem:** `LegacyShippingCalculator.calc(w, d, p, f)` — iç içe if'ler, sihirli sayılar, tek harf değişkenler. Parametreler:
- `w` (double): paket ağırlığı (kg)
- `d` (double): mesafe (km)
- `p` (boolean): premium müşteri mi
- `f` (boolean): kırılgan mı

Çalışır halde ama **kodun ne yaptığı okunamıyor**. Önce testlerle davranışı pinle, sonra refactor et.

## Adım adım rehber

1. `LegacyShippingCalculatorCharacterizationTest` aç. Assertion yazma; önce **kodu çalıştır** (bir main metodda veya REPL'de) ve çeşitli girişler için **gerçek** çıktıyı topla.
2. Şu giriş kombinasyonlarını pinle (en az):
   - `w=0.5, d=10, p=false, f=false` — çok hafif, yakın, standart
   - `w=3.0, d=40, p=false, f=false` — orta hafif, yakın
   - `w=3.0, d=40, p=true, f=false` — aynı ama premium
   - `w=7.0, d=80, p=false, f=true` — orta ağır, kırılgan
   - `w=12.0, d=300, p=false, f=false` — ağır, uzak
   - `w=12.0, d=300, p=true, f=true` — ağır, uzak, premium, kırılgan
   - `w=20.0, d=600, p=false, f=false` — çok ağır, çok uzak (500+ surcharge)
   - `w=20.0, d=600, p=true, f=false` — 500+ surcharge premium'ta YOK
   - `w=1.0, d=50` — sınır (distance multiplier geçişi)
   - `w=10.0, d=100` — sınır (weight ve distance geçişi aynı anda)
   - `w=-1, d=10` veya `w=1, d=0` — negatif/sıfır → BigDecimal.ZERO
3. Her bir kombinasyonu ayrı `@Test` veya tek bir `@ParameterizedTest @CsvSource` olarak yaz. Assertion'da `isEqualByComparingTo("<gercek_cikti>")`.
4. Tüm testler yeşil olunca istersen metodu refactor et (isimler, nested if'leri ayır, sihirli sayıları constant yap) — testler yeşil kaldığı SÜRECE davranış korundu demektir.

## Önemli notlar

- Characterization test "doğruluk" testi değildir; **regresyon kalkanıdır**.
- Bug'ları keşfedersen bile, ilk iş o bug'ı AYNI şekilde testle pinlemek (şimdilik). Refactor sırasında kazara fix etmek tehlikeli.
- Önce davranışı anlamak için logging / debug eklemek meşru; sonra geri al.

**İpuçları:**
- Double precision yüzünden sonuçları `BigDecimal.setScale(2, HALF_UP)` ile normalize ettim; assertion'da `isEqualByComparingTo("3.60")` şeklinde string kullan.
- `@ParameterizedTest @CsvSource` bu tür topluca pinleme için ideal.

**Nasıl çalıştırırım:**
```
mvn -Dtest=LegacyShippingCalculatorCharacterizationTest test
```
