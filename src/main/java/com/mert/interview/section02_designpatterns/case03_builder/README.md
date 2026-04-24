# Case 03 — Builder (Siparis Olusturma)

**Problem:** Bir siparis; musteri kimligi, birden fazla urun kalemi, opsiyonel indirim kodu ve teslimat adresinden olusur. Fluent API'li `Order.Builder` yazin. `build()` cagrildiginda musteri kimligi bos/null, urun kalemi listesi bos veya teslimat adresi bos/null ise `IllegalStateException` firlatin. `discountCode` opsiyoneldir.

**Imza:**
```java
Order.Builder builder = new Order.Builder();
Order order = builder
        .customerId("C-1")
        .addItem(item)
        .discountCode("SUMMER10") // opsiyonel
        .shippingAddress("Istanbul, TR")
        .build();
```

**Kisitlar:**
- `customerId` null veya blank ise `IllegalStateException("customerId zorunludur")` (mesaj aciklayici olmali).
- `items` bos ise `IllegalStateException("en az bir urun kalemi zorunludur")`.
- `shippingAddress` null veya blank ise `IllegalStateException("shippingAddress zorunludur")`.
- `discountCode` null olabilir.
- Tutarlar `BigDecimal` ile ifade edilir; `double` kullanmayin.

**Trendyol baglami:** Checkout akisinda siparis nesnesi kademeli olarak olusur (once musteri, sonra sepet, sonra teslimat, sonra kupon). Builder pattern immutable ve opsiyonel alanlar icin idealdir.

**Ipuclari:**
- Builder'da `List<OrderItem>` bicakcini her `addItem` cagrisinda buyutun.
- `build()` metodunu tek noktada validate edin; `IllegalStateException` atmak icin `String#isBlank()` kontrolleri yeterli.
- `Order` sinifi icin getter'lar ekleyin; kalem listesi icin savunmaci kopya (defensive copy) kullanmak iyi olur.

**Nasil calistiririm:**
```bash
mvn -Dtest=OrderBuilderTest test
```
