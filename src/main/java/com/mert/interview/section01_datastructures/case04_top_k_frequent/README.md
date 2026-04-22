# Case 04 — En Populer Urunler (Top K Frequent)

**Problem:** Trendyol musterilerinin satin aldigi urun kodlarini iceren bir liste ve bir `k` degeri verildiginde, en sik tekrar eden `k` urunu frekansa gore azalan sirada dondurun. Frekansi esit olan urunler arasinda alfabetik (artan) siralama uygulayin. `k` benzersiz urun sayisini asarsa mevcut tum urunler donulmelidir.

**Imza:**
```java
public List<String> topK(List<String> purchasedProducts, int k)
```

**Kisitlar:**
- `k = 0` ise bos liste donulmelidir.
- `purchasedProducts` bos ise bos liste donulmelidir (k degeri onemli degil).
- `k`, unique urun sayisindan buyukse, tum unique urunler siralanmis sekilde donulmelidir.
- Esit frekansta alfabetik siralama bozulmamalidir.

**Trendyol baglami:** Ana sayfadaki "bu hafta en cok satilanlar" banneri icin son 24 saatteki satin alma loglarindan en populer `k` urunu hesaplamak bu problemin dogrudan karsiligidir.

**Ipuclari:**
- Ilk gecen frekanslari `Map<String, Integer>` uzerinde toplayin.
- Siralama icin `PriorityQueue` veya `Comparator` zincirlenmis `stream().sorted()` kullanilabilir.
- Esitliklerde alfabetik siralamayi unutmayin; frekans azalan, isim artan.

**Nasil calistiririm:**
```bash
mvn -Dtest=ProductFrequencyAnalyzerTest test
```
