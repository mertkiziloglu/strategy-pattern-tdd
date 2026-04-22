# Case 01 — Mockito ile PriceCalculator Testi

**Problem:** `PriceCalculator` sinifi tamamen yazilmis ve calisir durumdadir. Sizin goreviniz onu Mockito ile izole bir sekilde test etmek. `ProductRepository` sahteleme (`@Mock`) ile beslenmeli, `calculateBasketTotal` metodunun tum dallari dogrulanmalidir.

**Imza (verili, degismeyecek):**
```java
public BigDecimal calculateBasketTotal(Map<String, Integer> productIdToQuantity)
```

**Kurallar — her `@Test` metodu sunlari dogrulamalidir:**
- `happyPath_calculatesTotal` — iki urunle sepet toplaminin `qty * price` toplami olarak dondugunu AssertJ ile dogrulayin.
- `singleProduct_returnsPriceTimesQuantity` — tek urun ve miktar 3 iken `price.multiply(3)` bekleyin.
- `productNotFound_throwsProductNotFoundException` — repository bazi urunleri eksik dondurdugunde `ProductNotFoundException` firlatilir.
- `outOfStock_throwsOutOfStockException` — urun `inStock=false` ise `OutOfStockException` firlatilir.
- `repository_isCalledWithCorrectIds` — `findAllByIds` cagrisinin sepetteki urun id'leri ile yapildigini `verify` + `ArgumentCaptor` ile dogrulayin.
- `emptyBasket_returnsZero` — bos `Map` verildiginde `BigDecimal.ZERO` doner ve repository cagrilmaz (`verifyNoInteractions`).

**Trendyol baglami:** Sepet toplama akisinda `ProductRepository` normalde bir veritabani veya uzak servis olur. Interview sirasinda gercek veritabani baglamadan dogrulamak istiyoruz, bu yuzden Mockito ile stub'lanmis bir repo uzerinden birim testi yaziyoruz.

**Ipuclari:**
- `@ExtendWith(MockitoExtension.class)`, `@Mock ProductRepository`, `@InjectMocks PriceCalculator` veya manuel constructor injection.
- `when(productRepository.findAllByIds(any())).thenReturn(List.of(...))` ile davranis stublayin.
- `ArgumentCaptor<List<String>>` ile gelen id listesinin icerigini `assertThat(captor.getValue()).containsExactlyInAnyOrder(...)` ile dogrulayin.
- Beklenen exception icin `assertThatThrownBy(() -> ...).isInstanceOf(...)` tercih edin.

**Nasil calistiririm:**
```bash
mvn -Dtest=PriceCalculatorTest test
```
