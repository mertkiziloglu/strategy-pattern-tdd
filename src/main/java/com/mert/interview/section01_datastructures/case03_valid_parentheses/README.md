# Case 03 — Gecerli Parantezler

**Problem:** Sadece `()`, `[]` ve `{}` karakterlerinden olusan bir string verildiginde, parantezlerin dogru sirada kapanip kapanmadigini soyleyen bir method yazin. Her acilan parantez, ayni tip kapanisla ve dogru sirayla esleserek kapatilmalidir.

**Imza:**
```java
public boolean isValid(String s)
```

**Kisitlar:**
- Bos string `""` gecerli kabul edilir (true doner).
- Girdi sadece parantez karakterleri icerir; harf veya bosluk yoktur varsayimi.
- Tek basina dengesiz sol veya sag parantez (`"("`, `")"`) gecersizdir.
- Ic ice ve ardisik parantez gruplari desteklenmelidir: `"{[]}"`, `"()[]{}"`.

**Trendyol baglami:** Urun ozellik filtrelerinin veya kampanya ifadelerinin gruplanmasinda ic ice parantezli ifadelerin dogrulamasi benzer bir problemdir.

**Ipuclari:**
- LIFO davranisi gerekiyor; `Deque<Character>` ile `Stack` kullanin.
- Acilan parantezleri yigina itin, kapanan parantez geldiginde yigin tepesini kontrol edin.
- Dongu bittiginde yigin bos ise string gecerlidir.

**Nasil calistiririm:**
```bash
mvn -Dtest=BracketValidatorTest test
```
