# Case 01 — God Class (SRP + OCP)

**Problem:** `OrderProcessor` tek bir `process` metodu icinde siparisi dogrular, indirimi hesaplar, odemeyi alir, bildirimi gonderir, loglar ve kaydeder. Odeme ve bildirim tipleri `if/else` / `switch` ile secilmektedir. Kod calismaktadir ve testler yesildir; amac davranisi bozmadan refactor etmektir.

**Imza (degistirmeyin):**
```java
public BigDecimal process(Order order, String paymentType, String notificationType)
```
Donus: kesilen nihai tutar (indirim uygulanmis). Yan etkiler: repoya yazma, bildirim gonderme.

**Kisitlar:**
- `paymentType` in {"credit", "paypal"}; baska deger `IllegalArgumentException`.
- `notificationType` in {"email", "sms"}; baska deger `IllegalArgumentException`.
- Null `order`, bos/negatif miktar, null musteri icin `IllegalArgumentException`.
- Indirim kurali: tutar >= 1000 ise %10, >= 500 ise %5, aksi halde %0.
- Toplam tutar `BigDecimal.setScale(2, RoundingMode.HALF_UP)` ile yuvarlanir.
- Bildirim ve repo tarafindaki sayaclar testlerde dogrulaniyor.

**Trendyol baglami:** Siparis akisinda validasyon, fiyat, odeme, bildirim ve depolama sorumluluklari tek sinifa sikistirildiginda yeni odeme saglayicisi veya bildirim kanali eklemek tum sinifi bozar. Gercek Trendyol backend'inde her sorumluluk ayri bir bileseni olmali.

**Ipuclari:**
- SRP ihlali: validasyon + fiyat + odeme + bildirim + repo + log hepsi ayni sinifta.
- OCP ihlali: `paymentType` ve `notificationType` icin `switch` var, yeni tip eklemek mevcut kodu degistiriyor. Strategy Pattern ile arayuzler cikarin.
- Onerilen parcalar: `OrderValidator`, `DiscountCalculator`, `PaymentHandler` arayuzu + `CreditCardPaymentHandler`, `PaypalPaymentHandler`, `NotificationSender` arayuzu + `EmailNotificationSender`, `SmsNotificationSender`, `OrderRepository`. `OrderProcessor` bunlari koordine eden ince bir orchestrator olsun.
- Testler davranisa bakar; sinif isimleri ve iskelet tamamen size kalmis. Hem starter hali hem refactor sonrasi yesil kalmali.
- `OrderProcessor`in public API'si aynen korunmalidir: `process(...)` imzasi ve `getSaved / getEmailsSent / getSmsSent / getCreditCharged / getPaypalCharged` getter'lari. Bu getter'lari refactor sonrasi icerideki bilesenlerden proxy olarak doldurabilirsiniz (ornegin fake/in-memory repo ve sayac tutan notification sender'lar).

**Nasil calistirirm:**
```bash
mvn -Dtest=OrderProcessorTest test
```
