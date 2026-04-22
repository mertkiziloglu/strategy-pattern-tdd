# Case 01 — Alisveris Sepeti ve Indirim Kurallari

**Problem:** Bir `ShoppingCart` sinifi urun ekleme, cikarma, ara toplam hesaplama ve bir `DiscountRule` stratejisi ile nihai toplami hesaplamayi desteklemelidir. Farkli indirim turleri (yuzde, kupon, ucretsiz kargo) Strategy Pattern araciligiyla degistirilebilir olmalidir. Ayrica birden fazla kurali sirayla uygulayan bir `CompositeDiscountRule` destegi gerekir.

**Imza:**
```java
public void add(CartItem item)
public void remove(String productId)
public BigDecimal subtotal()
public BigDecimal total(DiscountRule rule)

public interface DiscountRule {
    BigDecimal apply(BigDecimal subtotal, List<CartItem> items);
}
```

**Kurallar:**
- `PercentageDiscountRule(percent)` — ara toplamdan `subtotal * percent / 100` degerini cikarir (ornek: 10 demek %10 indirim).
- `CouponDiscountRule(code, flatAmount)` — ara toplamdan sabit `flatAmount` kadar dusulur. Sonuc negatif olamaz, sifirin altina inmez.
- `FreeShippingRule(threshold)` — eger `subtotal >= threshold` ise kargo ucreti (`15.00`) silinir; bu durumu kural "subtotal - 15.00" seklinde dondurur. Esik altindaysa degisiklik yapmaz.
- `CompositeDiscountRule(rules)` — kurallari listedeki sira ile uygular; her kuralin ciktisi bir sonraki kuralin girdisi olur.
- Para islemleri `BigDecimal` ile yapilmali, yuvarlama icin `HALF_UP` kullanilmalidir.

**Trendyol baglami:** Trendyol sepetinde ayni anda uye indirimi, kupon kodu ve kargo bedava kampanyasi birlikte calisabilir. Bu case bu stratejilerin birbirinden bagimsiz, birlesebilir ve test edilebilir kalmasini ogretir.

**Ipuclari:**
- Strategy Pattern: `DiscountRule` tek bir gorev yapar; sepet degismeden farkli indirim politikalari denenebilir.
- `subtotal()` hesabinda `BigDecimal.ZERO` ile baslayip `add` ile biriktirin; `stream().map(...).reduce(...)` da temiz durur.
- `remove` cagirildiginda ayni `productId` icin butun satirlar silinmeli; ayni urunden birden fazla satir eklenirse karariniz testlere uymali.

**Nasil calistiririm:**
```bash
mvn -Dtest=ShoppingCartTest test
```
