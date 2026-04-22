# Case 02 — Flash Sale Limiter

**Problem:** Bir flash sale urununde toplam stok, kullanici basina satin alma limiti ve zaman araligi birlikte kontrol edilmelidir. `FlashSale` sinifi verilen `Clock` ile zamani algilar ve `tryPurchase(userId, quantity)` cagrisini bir `FlashSaleResult` turune cevirir. Kullanici ayni urunu birden fazla kez alabilir ama toplamda kendi limitini asamaz.

**Imza:**
```java
public FlashSale(String productId, int totalStock, int perUserLimit,
                 Instant startAt, Instant endAt, Clock clock)
public FlashSaleResult tryPurchase(String userId, int quantity)
```

**Kurallar (FlashSaleResult turleri):**
- `NotStarted` — simdiki zaman `startAt`in oncesinde ise.
- `Ended` — simdiki zaman `endAt`e esit veya sonrasinda ise.
- `OutOfStock` — istenen miktar kalan stoktan buyukse (stok dusurulmez).
- `PerUserLimitExceeded` — ayni `userId`in birikmis alimi `perUserLimit`i asarsa (stok dusurulmez).
- `Success(userId, quantity, remainingStock)` — stok ve kullanici limiti uygunsa; stok atomik olarak dusurulur.
- Metot **thread-safe** olmalidir: ayni zamanda birden cok threadden gelen talepler tutarli olmali, stok eksiye dusmemelidir.
- `quantity <= 0` davranisi yok sayilmaz; `OutOfStock` donmek yerine `IllegalArgumentException` firlatilmasi tercih edilir (testlerde olmadigi icin davranisi secebilirsiniz).

**Trendyol baglami:** Trendyol mega indirim gunlerinde ayni anda yuzlerce binlerce kullanici tek bir urune ugrar. Zaman penceresi, kisi basi limit ve yarisma kosullarindan stogu koruma bu case'in ana egzersizidir.

**Ipuclari:**
- `Clock.fixed(...)` ile zaman testte sabitlenir; uretimde gercek saat uzerinden calisacak.
- Stok ve kullanici sayaclari icin `AtomicInteger` ve `ConcurrentHashMap` guzel ikilidir.
- `compareAndSet` ile stok dusumunu atomik kurmak yarisma kosulundan korur.

**Nasil calistiririm:**
```bash
mvn -Dtest=FlashSaleTest test
```
