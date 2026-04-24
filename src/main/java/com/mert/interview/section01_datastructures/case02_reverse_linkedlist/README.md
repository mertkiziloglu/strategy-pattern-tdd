# Case 02 — Bagli Listeyi Ters Cevir

**Problem:** Tek yonlu bagli liste (singly linked list) verildiginde, ayni listeyi hem iteratif hem de ozyineli (recursive) yontemle ters cevirip yeni bas dugumunu donduren iki method yazin. Bos liste ve tek dugumlu liste gibi uc durumlari da dogru islenmelidir.

**Imza:**
```java
public ListNode reverseIterative(ListNode head)
public ListNode reverseRecursive(ListNode head)
```

**Kisitlar:**
- Giris `null` olabilir; bu durumda `null` donulmelidir.
- Tek dugumlu listede ayni referans donulmelidir.
- Yeni dugum olusturmak yerine var olan dugumlerin `next` pointerlari guncellenmelidir (in-place).

**Trendyol baglami:** Musteri sepet gecmisi veya siparis adim akisi gibi zincirli veri yapilarinda, goruntuleme duzenini tersine cevirmek (en yeni → en eski) gercek bir ihtiyactir.

**Ipuclari:**
- Iteratif cozumde `prev`, `curr`, `next` uclusunu dongu boyunca tasiyin.
- Recursive cozumde once kuyruk kismini ters cevirin, sonra suanki dugumu yerine yerlestirin.
- Iki method da ayni sonucu uretmelidir; testler bunu karsilastiriyor.

**Nasil calistiririm:**
```bash
mvn -Dtest=LinkedListReverserTest test
```
