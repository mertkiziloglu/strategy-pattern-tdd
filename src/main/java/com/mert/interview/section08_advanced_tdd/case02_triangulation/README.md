# Case 02 — Triangulation

**TDD Dersi:** Triangulation (üçgenleme). Önce sabit (hardcoded) bir değerle testi yeşile çevir; sonra İKİNCİ bir kırmızı test yaz ve bu sayede genelleme yapmaya **zorlan**. Kod, sadece birden fazla testi karşılayabilmek için genelleşir.

**Problem:** Müşteri kademelerine göre indirim hesabı.
- `STANDARD` → %0
- `SILVER` → %5
- `GOLD` → %10
- `PLATINUM` → %15
- Bilinmeyen tier → `IllegalArgumentException`

**İmza:**
```java
public BigDecimal calculate(BigDecimal subtotal, String tier);
```

**Adım adım rehber — testleri TEK TEK aç:**
1. Test dosyasını aç. Test 2, 3, 4, 5'i yorum satırına al. Sadece **Test 1** (`standardTier_returnsSubtotalUnchanged`) aktif olsun.
2. Çalıştır → kırmızı. En küçük kodu yaz: `return subtotal;`. Yeşil! Evet, `tier` parametresine bile bakmadın — triangulation'ın özü bu.
3. **Test 2**'yi (`silverTier_appliesFivePercent`) aç. Çalıştır → kırmızı. Artık hardcoded dönemezsin; `tier`'a bakmak zorundasın.
   ```java
   if ("SILVER".equals(tier)) return subtotal.multiply(new BigDecimal("0.95"));
   return subtotal;
   ```
4. **Test 3** (`goldTier_appliesTenPercent`) → kırmızı → genelleme zorlayıcı. Artık bir `switch` ya da Map yaklaşımı doğal geliyor.
5. **Test 4** (parametreli — tüm tier × farklı subtotal) → formülün tamamını pin'ler.
6. **Test 5** (unknown tier → exception) → hata yolunu tamamlar.
7. **Refactor:** switch'i `Map<String, BigDecimal>` içine taşı ya da enum'a çevir. Testler yeşil kalmalı.

**İpuçları:**
- Hardcoded değerle geçmek "hile" değil — triangulation'ın tam olarak istediği şey.
- İkinci test genellemeyi tetikler; tek testle genelleme yapmaya çalışırsan testinle/kodunla aynı anda oynarsın.
- `BigDecimal` eşitliği `equals` yerine `compareTo` ile kontrol et (scale farkı yüzünden). AssertJ'in `isEqualByComparingTo` metodu uygundur.

**Nasıl çalıştırırım:**
```
mvn -Dtest=DiscountTest test
```
