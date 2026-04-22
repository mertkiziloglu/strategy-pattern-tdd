# Case 02 — Producer / Consumer Order Queue

**Problem:** Uretici thread'ler `Order` nesnelerini kuyruga ekliyor, tuketici thread'ler kuyruktan alip isliyor. Kuyruk bos iken `take` bloke olmali; `shutdown` cagrildiktan sonra tuketiciler temiz sekilde cikabilmeli ve yeni `submit` reddedilmeli.

**Imza:**
```java
public void submit(Order o)
public Order take() throws InterruptedException
public void shutdown()
public boolean isShutdown()
```

**Kisitlar:**
- `BlockingQueue<Order>` kullanin (tercih: `LinkedBlockingQueue`).
- `submit(null)` -> `NullPointerException` (BlockingQueue sozlesmesi).
- `shutdown`tan sonra `submit` -> `IllegalStateException("shutdown")`.
- `shutdown`tan sonra `take` sadece kuyrukta bekleyen siparisleri donmeli; kuyruk bosalinca daha fazla bekletmeyip `null` donmeli ki tuketiciler cikabilsin.
- `Order` sadece bir `String id` tutan bir record.

**Trendyol baglami:** Siparis pipeline'inda odeme, stok ayirma, bildirim gibi adimlar ayri worker pool'lar tarafindan tuketilir. Producer-consumer patterni burada temel yapi tasidir; graceful shutdown dagitik deploy sirasinda veri kaybini onler.

**Ipuclari:**
- `LinkedBlockingQueue.put/take` metodlari zaten bloke eder.
- Graceful shutdown icin bir `volatile boolean shutdown` bayragi tutun; `take` icinde `poll(timeout)` kullanarak periyodik olarak bayragi kontrol edin.
- Alternatif: shutdown aninda queue'ya sentinel (zehirli hap) yerlestirip tuketicilere cikis sinyali verin.

**Nasil calistiririm:**
```bash
mvn -Dtest=OrderProcessingQueueTest test
```
