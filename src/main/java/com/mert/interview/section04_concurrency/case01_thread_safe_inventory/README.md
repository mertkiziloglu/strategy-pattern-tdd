# Case 01 — Thread-Safe Inventory

**Problem:** Coklu thread'in ayni anda rezervasyon talep edebildigi bir stok yoneticisi yazin. `tryReserve` mevcut stoku ATOMIK olarak azaltmali; stok yetmiyorsa `false` donmeli; yettiginde `true` donup tam olarak istenen miktari dusmeli. Toplam basarili rezervasyon hicbir zaman baslangic stoktan fazla olamaz (oversell yok).

**Imza:**
```java
public void addStock(String productId, int count)
public boolean tryReserve(String productId, int count)
public int getStock(String productId)
```

**Kisitlar:**
- `count` pozitif olmali, aksi halde `IllegalArgumentException`.
- `productId` null/bos olamaz.
- Bilinmeyen urun icin `getStock` 0 doner, `tryReserve` `false` doner.
- `tryReserve` tamamen atomik; `check-then-act` racine izin verilmez.
- Kullanilabilir API'ler: `ConcurrentHashMap`, `AtomicInteger`, `synchronized`, `compute*` metodlari. Disaridan bagimlilik yok.

**Trendyol baglami:** Flash sale anlarinda ayni urune yuzlerce istek ayni milisaniyede dusebilir. Oversell olmamasi icin stok azaltma kritik bir atomik islemdir; bu patern Trendyol'un siparis veya sepet servislerinin cekirdeginde bulunur.

**Ipuclari:**
- `HashMap<String, Integer>` ile `get` + `put` iki asamadir; aralarina baska thread girebilir. Yarisi kayip.
- `ConcurrentHashMap.compute` atomik bir read-modify-write saglar.
- Alternatif: `ConcurrentHashMap<String, AtomicInteger>` + CAS dongusu (`compareAndSet`).

**Nasil calistirirm:**
```bash
mvn -Dtest=InventoryTest test
```
