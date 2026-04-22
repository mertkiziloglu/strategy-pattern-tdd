# Case 01 — Two Sum

**Problem:** Bir tamsayı dizisi ve bir hedef değer verildiğinde, toplamı hedefe eşit olan iki farklı elemanın indekslerini bulmanız gerekiyor. Her girdide tam olarak bir çözüm olduğunu varsayın. Aynı elemanı iki kez kullanamazsınız. Çözüm bulunamazsa boş bir dizi (`new int[0]`) döndürün.

**İmza:**
```java
public int[] findIndices(int[] nums, int target)
```

**Kısıtlar:**
- `nums.length` 0 veya daha büyük olabilir (boş dizi girdisi mümkün).
- Dizide tekrar eden değerler bulunabilir; bu durumda farklı indeksler döndürülmelidir.
- Çözüm yoksa boş `int[]` döndürün, exception fırlatmayın.
- Dönüş dizisindeki indekslerin sırası önemli değildir ancak iki farklı indeks olmalıdır.

**Trendyol bağlamı:** Sepetteki iki ürünün fiyat toplamı ile belirli bir kampanya eşiğini yakalayan kombinasyonu bulmak bu problemin pratik karşılığıdır (ör. "toplam 500 TL kuponuna uyan iki ürünü tespit et").

**İpuçları:**
- İç içe iki döngü O(n^2) çalışır; daha iyisi mümkün mü düşünün.
- `HashMap` kullanarak "bu sayının tamamlayıcısını daha önce gördüm mü?" sorusuna O(1) cevap verebilirsiniz.
- Dönüş değerini erken oluşturmak yerine eşleşmeyi bulur bulmaz geri dönün.

**Nasıl çalıştırırım:**
```bash
mvn -Dtest=TwoSumTest test
```
