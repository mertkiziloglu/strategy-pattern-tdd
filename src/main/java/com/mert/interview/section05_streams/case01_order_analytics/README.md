# Case 01 — Order Analytics (Streams)

**Problem:** Siparis listesi uzerinde dort analitik hesaplamayi Stream API ile yazin: kategoriye gore toplam ciro, duruma gore siparis sayisi, ciroya gore en iyi N musteri ve ortalama siparis tutari.

**Imza:**
```java
public Map<String, BigDecimal> totalRevenueByCategory(List<Order> orders)
public Map<OrderStatus, Long> countByStatus(List<Order> orders)
public List<String> topNCustomersByRevenue(List<Order> orders, int n)
public BigDecimal averageOrderValue(List<Order> orders)
```

**Kisitlar:**
- `totalRevenueByCategory`: sadece `PAID` ve `SHIPPED` siparisler sayilir. Sonuc `BigDecimal` degerleri kategoriye gore gruplanir.
- `countByStatus`: her statu icin sayimi doner; hic siparis olmayan statu map'te yer almaz.
- `topNCustomersByRevenue`: tum siparisleri (iptal edilenler dahil degil: sadece `PAID/SHIPPED`) musteriye gore toplar, en yuksekten dusege siralar ve ilk `n` musteri ID'sini verir. Esitlikte musteri ID'si alfabetik kucuk olan onde gelir.
- `averageOrderValue`: `CANCELLED` siparisleri haric tutarak ortalamayi doner. Hic siparis yoksa `BigDecimal.ZERO`. Yuvarlama: `setScale(2, RoundingMode.HALF_UP)`.
- Null liste veya `n < 0` icin `IllegalArgumentException`.

**Trendyol baglami:** Gunluk/saatlik ciro raporlari, segmentasyon icin en iyi musteriler ve kategori bazli satis gorunumleri bir e-ticaret platformunun ana gosterge panelinin bel kemigidir.

**Ipuclari:**
- `Collectors.groupingBy` + `Collectors.reducing(BigDecimal.ZERO, ..., BigDecimal::add)` kombinasyonu kategori ciroyu verir.
- `Map.Entry.comparingByValue(Comparator.reverseOrder())` ile siralama, sonra `.map(Entry::getKey).limit(n).toList()`.
- Ortalama icin `BigDecimal.divide(new BigDecimal(count), 2, RoundingMode.HALF_UP)`.

**Nasil calistiririm:**
```bash
mvn -Dtest=OrderAnalyticsTest test
```
