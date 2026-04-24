# Trendyol Backend Mülakat Antrenman Repo'su

Live coding mülakatına hazırlanmak için 8 bölüm, 28 case. Her case TDD akışıyla çalışır: testi oku → koşturup kırmızı gör → implementasyonu yaz → yeşile çevir.

## Nasıl Çalışır

- Her case `com.mert.interview.sectionXX_konu.caseNN_isim` paketinde kendi klasöründe.
- Her case içinde `README.md` → problemi, imzayı, kısıtları, ipuçlarını verir.
- Main kod içinde method gövdeleri `throw new UnsupportedOperationException("TODO: implement")` (veya SOLID bölümünde: bilerek kötü yazılmış çalışır kod).
- Test sınıfı baştan hazır ve kırmızı — senin işin yeşile çevirmek.
- Section 07 ve Section 08'de bazı case'ler ters: kod hazır, testleri **sen** yazacaksın.

## Komutlar

```bash
# Tek bir case'i çalıştır
mvn -Dtest=TwoSumTest test

# Bir bölümün tamamını çalıştır
mvn -Dtest='com.mert.interview.section01_datastructures.**' test

# Hepsini çalıştır (mevcut strategypatterntdd dahil)
mvn test

# Sadece derle (test koşmadan)
mvn test-compile
```

## Bölümler

| # | Bölüm | Case Sayısı | Odak |
|---|---|---|---|
| 01 | Data Structures & Algorithms | 4 | TwoSum, LinkedList reverse, bracket validation, top-K frequent |
| 02 | Design Patterns | 3 | Observer (EventBus), Factory, Builder |
| 03 | SOLID Refactoring | 2 | God class → ayrıştır, hardcoded deps → DIP + mock |
| 04 | Concurrency | 2 | Thread-safe stok, producer-consumer sipariş kuyruğu |
| 05 | Streams (Java 8+) | 2 | Order analytics, katalog filtresi |
| 06 | Trendyol E-commerce Cases | 3 | Sepet + indirim kuralları, flash sale, order state machine |
| 07 | Test Yazma | 3 | Mockito, `Clock` enjeksiyonu, MockMvc (@WebMvcTest) |
| 08 | **Advanced TDD** | 8 | Red-Green-Refactor, triangulation, test doubles, builder, parametrik, characterization, outside-in, Clock/UUID |

## Önerilen Çalışma Sırası

**Isınma (algoritma + pattern temeli):**
01 → 02

**Dizayn düşüncesi:**
03 → 05

**Sistem düşüncesi (senior sinyali):**
04 → 06

**Test yazma becerisi:**
07

**TDD ileri seviye — her gün 1-2 case:**
08 (önerilen sıra: case01 → 02 → 05 → 03 → 04 → 08 → 06 → 07)

## Mülakat Günü İçin İpuçları

- Case çözerken **önce testi oku**, imzayı anlamadan kod yazma.
- Edge case'leri sözlü belirt: null input, boş liste, negatif sayı, eş anlı erişim.
- `BigDecimal` kullan para için, asla `double`. Trendyol bu detaya bakar.
- Concurrency case'lerinde "hangi state paylaşılıyor?" diye sor kendine — hammer testleri bunu yakalar.
- Outside-In TDD'de (08/case07) her katmanı bir sonrakini **mock'layarak** yaz — içeriye inmeden önce sözleşmeyi sabitle.
- Test isimlendirmede `should_returnX_when_Y` kalıbı — `@DisplayName` ile Türkçe açıklama eklersen reviewer sever.

## Repo Yapısı

```
src/
├── main/java/com/mert/
│   ├── strategypatterntdd/   ← mevcut (Strategy + Chain of Responsibility)
│   └── interview/             ← antrenman case'leri
│       ├── section01_datastructures/
│       ├── section02_designpatterns/
│       ├── section03_solid/
│       ├── section04_concurrency/
│       ├── section05_streams/
│       ├── section06_ecommerce/
│       ├── section07_test_writing/
│       └── section08_advanced_tdd/   ← TDD ileri seviye
└── test/java/com/mert/interview/   ← aynı paket yapısının aynası
```
