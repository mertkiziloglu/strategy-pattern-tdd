# Case 02 — Product Catalog Filter (Streams)

**Problem:** Urun listesi ve kriter (hepsi opsiyonel) alan bir filtre yazin. Kriterdeki null alanlar ihmal edilir; dolu alanlar AND ile birlestirilir. Siralama `sortBy` ile yapilir; null ise orijinal sira korunur.

**Imza:**
```java
public List<Product> filter(List<Product> products, ProductFilterCriteria criteria)
```

**Kisitlar:**
- `category` esit mi kontrolu (case-sensitive).
- `minPrice` / `maxPrice` dahil (inclusive). Ikisi de varsa `minPrice > maxPrice` ise `IllegalArgumentException`.
- `minStock` dahil.
- `minRating` dahil (`>=`).
- `sortBy`: `PRICE_ASC`, `PRICE_DESC`, `RATING_DESC`, `NAME_ASC`. Null ise giris sirasi korunur.
- `products` null ise `IllegalArgumentException`. Bos liste girdisi gecerli; bos liste doner.
- `criteria` null ise `IllegalArgumentException`.

**Trendyol baglami:** Kategori sayfalarinda fiyat araligi, stokta olma, rating, populerlige gore siralama gibi filtre kombinasyonlarini cevap vermek bu sinifin gorevi.

**Ipuclari:**
- `Stream<Product>` uzerinde zincirlenmis `filter` cagrilari; null alanlari `Objects.isNull` ile atlayin.
- `Comparator.comparing(Product::price)`, `Comparator.comparing(Product::rating).reversed()` gibi kompozisyonlar.
- BigDecimal karsilastirmasi icin `.compareTo(...)` kullanin, `equals` kullanmayin (scale farki yanilticidir).

**Nasil calistiririm:**
```bash
mvn -Dtest=ProductCatalogFilterTest test
```
