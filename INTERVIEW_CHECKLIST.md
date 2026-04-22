# Trendyol Live Coding — Cep Kılavuzu

Bu belge canlı coding sırasında **kendine hatırlatman için** hızlı bir referanstır.
Her başlığı sesli düşünürken (pair programming!) telaffuz etmen avantaj sağlar: mülakatçı
"neyi neden yaptığını" duymak ister.

---

## 0) İlk 5 Dakika Refleksi

1. **Kodu tarama** — domain, ana sınıflar, ne yapıyor? Bir cümleyle özetle.
2. **Test var mı, çalışıyor mu?** `mvn test` ile baseline al. (Yeşil değilse önce yeşile çek.)
3. **Code smell listesi çıkar** (sesli): long method, god class, primitive obsession, duplication, feature envy, shotgun surgery, magic number.
4. **Hedefi netleştir**: "Önce X'i refactor edip testleri koruyacağım, sonra yeni davranışı TDD ile ekleyeceğim." — mülakatçıyla anlaş.

---

## 1) TDD Disiplini — Red / Green / Refactor

| Adım | Kural | Tipik hata |
|------|-------|------------|
| **RED** | Testi yaz, **mutlaka çalıştır** ve kırmızı gör. Test mesajını oku. | Testi yazıp çalıştırmadan implementasyona geçmek. |
| **GREEN** | **En basit** çözüm. Hardcode bile olabilir ("fake it till you make it"). | Fazladan özellik eklemek, "gelecekte lazım olur" mantığı. |
| **REFACTOR** | Testler yeşilken üretimi **ve** test kodunu temizle. Her küçük adımda tekrar koştur. | Test kırıkken refactor etmek; aynı anda kod + test değiştirmek. |

Triangulation: İki somut test farklı sonuç istiyorsa generalize et. **Tek testle genelleştirme**.

Baby steps — bir adımda tek bir anlamlı değişiklik. Sık commit atma alışkanlığı mülakatçıya "disiplinli" izlenimi verir.

---

## 2) SOLID Sözel Tetikleri

Her prensibi hem **tanımlayabil** hem kod üzerinde **parmağınla göster**.

### S — Single Responsibility
- "Bu sınıfın değişmesi için **kaç sebep** var?" İkiden fazlaysa böl.
- Sinyaller: `and`, `veya`, `Util`, 300+ satır sınıf, private metod yığını, bir sınıfın hem DB hem email hem validation yapması.
- Refactor: Extract Class, Extract Method.

### O — Open/Closed
- "Yeni davranış eklemek için mevcut sınıfı **değiştirmek zorunda** kalıyor muyum?"
- Sinyaller: `if/else`-zinciri tipe göre, `switch(type)`, enum + büyük switch.
- Refactor: Strategy, Polymorphism, `Map<String, Strategy>` Spring injection (bu projedeki `PaymentService` tam örneği).

### L — Liskov Substitution
- "Alt sınıf parent kontratını **bozuyor mu**?" (exception atıyor, null dönüyor, önkoşulu sıkılaştırıyor mu?)
- Klasik örnek: `Square extends Rectangle` + `setWidth`.
- Çözüm: Davranışsal uyumsuzluk varsa inheritance yerine composition.

### I — Interface Segregation
- "İstemci **kullanmadığı metodlara bağımlı mı**?" (`UnsupportedOperationException` atmak zorundaysa → kötü koku)
- Refactor: Büyük interface'i rol bazlı parçala (`Reader`, `Writer`, `Closer`).

### D — Dependency Inversion
- "Yüksek seviye modül **somut sınıfa** mı bağımlı, yoksa **soyutlamaya** mı?"
- Sinyaller: `new SmtpEmailSender()` servisin içinde, `static` util çağrısı, `DriverManager.getConnection(...)` servis katmanında.
- Refactor: Constructor injection + interface. Bu projedeki `UserRegistrationService` tam örneği.

---

## 3) Clean Code Mikro-Kurallar

### İsimlendirme
- Niyet açıklamalı: `d` → `elapsedTimeInDays`.
- Yanıltıcı olma: `accountList` aslında `Set` ise → `accounts`.
- Telaffuz edilebilir olsun: `genymdhms` → `generationTimestamp`.
- Boolean: `is`, `has`, `can` prefix'i (`isEligible`).

### Fonksiyonlar
- **Tek iş** yap, **küçük** ol (ekrana sığsın — 20 satır ideali).
- Parametre sayısı: 0 > 1 > 2 > 3. Flag parametresi (`boolean`) = kokulu.
- Command-Query ayrımı: metod ya bir şey yapar ya da bir şey döner, ikisini aynı anda değil.
- Early return — nested `if` yerine guard clauses.

### Yorumlar
- **Kötü yorum = üretim kodunun kötü olduğunu kabul etmek.** Kod kendini anlatsın.
- Yazılması gereken: **niye** (gerekçe, gizli kısıtlar), **ne değil** (kodu tekrar anlatan yorum).

### Hatalar
- `null` döndürme → `Optional` veya boş koleksiyon.
- Checked exception'ı iş mantığına yayma — framework/boundary seviyesinde yakala.
- Exception mesajı context'li olsun: "Unsupported payment type: CRYPTO" > "invalid".

### Test Kodu
- Test kodu **da üretim kodu** — aynı temizlik kuralları geçerli.
- AAA deseni: **Arrange / Act / Assert** boşluklarla ayır.
- Test adı: `metod_durum_beklenenSonuc` — `processPayment_whenTypeUnknown_throwsException`.
- Tek testte tek kavram iddia et. Bir `@Test` içinde 5 farklı assertion ≠ 5 test.

---

## 4) Mülakat Sırasında Diyalog Tetikleri

"Sesli düşünürken" aşağıdakileri **doğal** şekilde söyle:

- "Önce baseline alıyorum — testleri koşturup yeşil/kırmızı resmi görelim."
- "Burada bir `if/else` zinciri var, bu klasik OCP ihlali. Strategy ile açalım mı?"
- "Bu metodun adını `validate` yapıyorum çünkü ikinci sorumluluk taşıyor; ayrıştıralım."
- "Önce kırmızı test yazayım, implementasyona sonra geleceğim."
- "Bu refactor'un davranışı değiştirmediğinden emin olmak için testleri tekrar koşturuyorum."
- "Şu an **en basit** çalışan kodu yazıyorum, sonraki testte genelleştireceğim."
- **Soru sormaktan çekinme**: "Kullanıcı boş amount gönderirse domain kuralı ne? Exception mı, default 0 mı?"

---

## 5) Mülakat Bitiminde Mini Post-mortem (Ekstra Puan)

Zaman kalırsa sesli özet:
1. "Şu anki tasarımın güçlü yanı X — kolay yeni strateji eklenir."
2. "Zayıf yanı Y — ilerde Z problemi çıkarsa şöyle genişletilebilir."
3. "Eklemediğim ama eklemem gerekenler: retry, logging, metrics."

Bu, seni sadece "kod yazan" değil, **tasarımcı** konumuna çeker.

---

## 6) Kırmızı Bayraklar (Kaçın!)

- ❌ Testsiz, direkt implementasyon.
- ❌ `//TODO` bırakıp geçmek (sözlü bile olsa justify et).
- ❌ Aynı anda hem üretim kodu hem test değiştirmek.
- ❌ "Bu kod zaten çalışıyor, dokunmayayım" → kokulu kodu savunma.
- ❌ Sessizlik. Mülakatçı kafanın içini göremez.
- ❌ Ezberlediğin pattern'i zorla uygulamak (YAGNI — şu anki ihtiyaç değilse yapma).

---

## 7) Tekrar Etmen Gereken Mini-Örnekler (bu repo içinde)

- Strategy Pattern → `strategypatterntdd/service/PaymentService.java` (Map injection ile OCP)
- DIP ihlali & çözümü → `interview/section03_solid/case02_dip_hardcoded_dependencies/`
- SRP ihlali & çözümü → `interview/section03_solid/case01_srp_ocp_god_class/OrderProcessor.java`
- Red-Green-Refactor → `interview/section08_advanced_tdd/case01_red_green_refactor_fizzbuzz/`
- Triangulation → `interview/section08_advanced_tdd/case02_triangulation/Discount.java`
- Test doubles (mock vs stub) → `interview/section08_advanced_tdd/case03_test_doubles_compared/`
