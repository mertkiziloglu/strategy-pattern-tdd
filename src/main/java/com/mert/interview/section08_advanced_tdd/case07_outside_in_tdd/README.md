# Case 07 — Outside-In TDD (London School)

**TDD Dersi:** Outside-In TDD. Dış katmandan (kullanıcıya en yakın olan) başla; bir sonraki katmanı **mock** ile temsil et; o katmanın kontratını testte netleştirdikten sonra ONU implemente et; bu sırada bir sonraki katmanı yine mock'la; böyle iç içe ilerle. "Contract-first, implementation-later."

**Problem:** Bir uç nokta:
```
GET /products/{id}/recommendations
```
Bu çağrı, ürünün kategorisini bulur, aynı kategoride benzer ürünlerden en iyi 5'ini döner.

## Katman sırası (DIŞARIDAN İÇERİYE)

1. **`RecommendationController`** — Spring `@RestController`. `@WebMvcTest` ile dilim testi. `RecommendationService` **mock**.
2. **`RecommendationService`** — plain unit test. `ProductRepository` ve `RecommendationEngine` **mock**.
3. **`RecommendationEngine`** — pure unit test. Bağımlılık yok (veya deterministik input).

## Adım adım rehber

### Aşama 1 — Controller (en dışarı)

1. `RecommendationControllerTest` aç. `@WebMvcTest(RecommendationController.class)`, `@MockBean RecommendationService`.
2. `when(service.recommendFor("p1")).thenReturn(List.of(new Product(...)))`.
3. `mockMvc.perform(get("/products/p1/recommendations"))` → status 200, JSON array uzunluğu, ilk eleman alanları.
4. Controller body'yi implemente et: `return service.recommendFor(id);`
5. Test yeşil. Bir katman içeri.

### Aşama 2 — Service

1. `RecommendationServiceTest` aç. `@Mock ProductRepository`, `@Mock RecommendationEngine`.
2. Senaryolar:
   - Ürün yok → `NoSuchElementException` (kontrat seçimi — README'de pinledik).
   - Ürün var → `productRepository.findByCategory` ile adaylar alınır, `engine.topRelated(seed, candidates, 5)` sonucu döner.
3. Service'i implemente et.
4. Yeşil. Bir katman içeri.

### Aşama 3 — Engine

1. `RecommendationEngineTest` aç. Deterministik input verip doğru sıralama/kırpma davranışını test et.
   - "seed'in kendisi filtrelenir"
   - "limit kadar eleman döner"
   - "price yakınlığına göre sıralama" (basit skor: `|p1.price - p2.price|` küçük olan önde)
2. Engine'i implemente et.

## Kontrat özeti

- `recommendFor(id)`:
  - `productRepository.findById(id).orElseThrow(NoSuchElementException::new)`
  - `candidates = productRepository.findByCategory(seed.category()).stream().filter(p -> !p.id().equals(seed.id())).toList()`
  - `return engine.topRelated(seed, candidates, 5);`

**İpuçları:**
- London School: mock odaklı. Her katman sadece **doğrudan bağımlılığıyla** etkileşimini test eder.
- Chicago School bunun tersini tercih eder (state-based, inside-out). İkisi de geçerli; burada Outside-In'i öğreniyoruz.
- Her katmana geçerken yeşil olduğundan emin ol.

**Nasıl çalıştırırım:**
```
mvn -Dtest=RecommendationControllerTest test
mvn -Dtest=RecommendationServiceTest test
mvn -Dtest=RecommendationEngineTest test
```
