# Cheatsheet — Mülakat Günü Hızlı Referans

Live coding'de syntax unuttuğunda bak. Çözüm değil, hatırlatma.

## JUnit 5

```java
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Sepet hesaplamaları")
class CartTest {

    @BeforeAll static void setUpAll() { }
    @BeforeEach void setUp() { }
    @AfterEach void tearDown() { }
    @AfterAll static void tearDownAll() { }

    @Test
    @DisplayName("boş sepet 0 döner")
    void empty_cart_returns_zero() { }

    @Test
    void throws_when_null() {
        assertThrows(IllegalArgumentException.class, () -> cart.add(null));
    }

    @Nested
    @DisplayName("İndirim uygulandığında")
    class WhenDiscountApplied { }

    @Disabled("after refactor")
    @Test void notYet() { }

    @Timeout(5) // saniye
    @Test void fastEnough() { }
}
```

### Parameterized

```java
@ParameterizedTest
@ValueSource(ints = {1, 2, 3})
void valueSource(int n) { }

@ParameterizedTest
@CsvSource({
    "100, STANDARD, 100",
    "100, SILVER,   95",
    "100, GOLD,     90"
})
void csvSource(BigDecimal in, String tier, BigDecimal expected) { }

@ParameterizedTest
@MethodSource("passwordCases")
void methodSource(String password, Strength expected) { }

static Stream<Arguments> passwordCases() {
    return Stream.of(
        Arguments.of("abc", Strength.WEAK),
        Arguments.of("Abc123!@#", Strength.STRONG)
    );
}

@ParameterizedTest
@EnumSource(OrderStatus.class)
void everyStatusHasName(OrderStatus s) { }

@ParameterizedTest
@NullAndEmptySource
@ValueSource(strings = {"   ", "\t"})
void blankInputs(String s) { }
```

## AssertJ (tercih et)

```java
import static org.assertj.core.api.Assertions.*;

assertThat(result).isEqualTo(expected);
assertThat(list).containsExactly("a", "b");           // sıra önemli
assertThat(list).containsExactlyInAnyOrder("b", "a"); // sıra önemsiz
assertThat(list).hasSize(3).contains("a").doesNotContain("z");
assertThat(map).containsEntry("key", "value").hasSize(2);
assertThat(str).startsWith("Foo").endsWith("Bar").contains("oB");

// BigDecimal karşılaştırmasında isEqualByComparingTo kullan
assertThat(price).isEqualByComparingTo("99.90");

// Exception
assertThatThrownBy(() -> service.call(null))
    .isInstanceOf(IllegalArgumentException.class)
    .hasMessageContaining("null");

// Optional
assertThat(opt).isPresent().contains(value);
assertThat(opt).isEmpty();

// Nested
assertThat(order)
    .extracting(Order::getId, Order::getTotal)
    .containsExactly("ORD-1", new BigDecimal("100"));
```

## Mockito

```java
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.*;
import org.mockito.junit.jupiter.*;

@ExtendWith(MockitoExtension.class)
class ServiceTest {
    @Mock ProductRepository repo;
    @Mock EmailSender email;
    @InjectMocks PriceCalculator calculator;
    @Captor ArgumentCaptor<Order> orderCaptor;
}
```

### Stubbing

```java
when(repo.findById("1")).thenReturn(product);
when(repo.findById(anyString())).thenReturn(product);
when(repo.findById("missing")).thenThrow(new NotFoundException());

// void method
doNothing().when(email).send(any(), any(), any());
doThrow(new MailException()).when(email).send(any(), any(), any());

// Ardışık çağrılar
when(clock.instant()).thenReturn(t1).thenReturn(t2);
```

### Verify

```java
verify(repo).findById("1");                 // tam 1 kez
verify(repo, times(2)).save(any());
verify(repo, never()).delete(any());
verify(repo, atLeastOnce()).findById(any());
verifyNoInteractions(email);
verifyNoMoreInteractions(repo);

// Argument capture
verify(repo).save(orderCaptor.capture());
assertThat(orderCaptor.getValue().getId()).isEqualTo("ORD-1");

// InOrder
InOrder inOrder = inOrder(repo, email);
inOrder.verify(repo).save(any());
inOrder.verify(email).send(any(), any(), any());
```

## MockMvc (@WebMvcTest)

```java
@WebMvcTest(ProductController.class)
class ProductControllerTest {
    @Autowired MockMvc mockMvc;
    @MockBean ProductService service;
    @Autowired ObjectMapper objectMapper;

    @Test
    void get_returns_200() throws Exception {
        when(service.findById("1")).thenReturn(new ProductDto(...));

        mockMvc.perform(get("/products/{id}", "1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value("1"))
            .andExpect(jsonPath("$.price").value(99.90));
    }

    @Test
    void post_returns_201() throws Exception {
        mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new CreateProductRequest("X", new BigDecimal("10")))))
            .andExpect(status().isCreated())
            .andExpect(header().exists("Location"));
    }
}
```

## Java 8+ Streams

```java
// Filtreleme + map + toplama
List<String> names = orders.stream()
    .filter(o -> o.getStatus() == PAID)
    .map(Order::getCustomerName)
    .distinct()
    .sorted()
    .toList();  // Java 16+ (mutable istiyorsan .collect(toList()))

// Gruplama
Map<String, List<Order>> byCategory = orders.stream()
    .collect(Collectors.groupingBy(Order::getCategory));

Map<OrderStatus, Long> countByStatus = orders.stream()
    .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()));

Map<String, BigDecimal> sumByCategory = orders.stream()
    .collect(Collectors.groupingBy(
        Order::getCategory,
        Collectors.reducing(BigDecimal.ZERO, Order::getAmount, BigDecimal::add)));

// Top N
List<Order> top5 = orders.stream()
    .sorted(Comparator.comparing(Order::getAmount).reversed())
    .limit(5)
    .toList();

// Ortalama (BigDecimal ile toplamı say say!)
BigDecimal avg = sum.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);

// Partitioning (boolean bazlı)
Map<Boolean, List<Order>> paidOrNot = orders.stream()
    .collect(Collectors.partitioningBy(o -> o.getStatus() == PAID));
```

## Concurrency Idioms

```java
// Atomic counter
AtomicInteger counter = new AtomicInteger(0);
counter.incrementAndGet();
counter.compareAndSet(expected, newValue);

// ConcurrentHashMap ile compute
map.compute(key, (k, v) -> v == null ? 1 : v + 1);
map.computeIfAbsent(key, k -> new ArrayList<>()).add(item);

// BlockingQueue producer-consumer
BlockingQueue<Order> queue = new LinkedBlockingQueue<>(100);
queue.put(order);          // bloklar, dolu ise bekler
Order o = queue.take();    // bloklar, boş ise bekler
queue.offer(order, 1, SECONDS); // timeout

// Test'te thread hammering
ExecutorService pool = Executors.newFixedThreadPool(100);
CountDownLatch startGate = new CountDownLatch(1);
CountDownLatch endGate = new CountDownLatch(100);
for (int i = 0; i < 100; i++) {
    pool.submit(() -> {
        startGate.await();
        inventory.tryReserve("P1", 1);
        endGate.countDown();
    });
}
startGate.countDown();          // herkese aynı anda yeşil
endGate.await(5, SECONDS);
pool.shutdown();
```

## TDD Disiplin Kontrol Listesi

1. **Kırmızı**: Teste önce yaz. Çalıştır. Kırmızı görmeden devam etme.
2. **Yeşil**: Yeşile geçecek **EN KÜÇÜK** kodu yaz. Hardcoded dönsene başla gerekirse — ikinci test seni genellemeye zorlar.
3. **Refactor**: Yeşilken düzenle. Test kırılırsa geri al. Yeni davranış ekleme — sadece temizlik.
4. Bir seferde **bir** test. İleri atlama.
5. Test isimleri: `should_X_when_Y` veya `@DisplayName` ile Türkçe açıklama.
6. Edge case'leri sözlü belirt: null, boş, negatif, eşzamanlılık. Mülakat sinyali.

## Mülakat Sinyalleri (Trendyol odaklı)

- `BigDecimal` kullan para için. `double` kullanırsan takılırlar.
- `Instant` + `Clock` zaman için. `new Date()` veya `System.currentTimeMillis()` görürlerse kaş çatarlar.
- Equals/hashCode'u `record` ile otomatikleştir, POJO'da mümkünse IDE ile üret.
- Immutability: field'lar `final`, collection dönüşlerinde `List.copyOf()` veya `Collections.unmodifiableList()`.
- Null safety: `Optional` dönüş tipleri için, field için değil. Parametreleri `Objects.requireNonNull` ile koru.
- Exception: kontrol edilebilir input için `IllegalArgumentException`; state problemi için `IllegalStateException`; domain için kendi `*Exception`.
- Log'lama: `System.out` değil, SLF4J. Ama mülakatta bahsetmen yeterli; kodda bırakabilirsin zaman kazanmak için.

## Yaygın Tuzaklar

- `BigDecimal.equals` scale'e duyarlı; `isEqualByComparingTo` kullan.
- `HashMap` thread-safe değil; concurrent case'lerde `ConcurrentHashMap`.
- Stream'i iki kez kullanma — bir kez tüketilir.
- Mockito: `when(real.method())` çalışmaz, mock objeye ihtiyacın var (`@Mock` veya `mock(Class.class)`).
- `@Mock` için `@ExtendWith(MockitoExtension.class)` unutma.
- `@WebMvcTest` sadece controller katmanını yükler, `@Service`/`@Repository` bean'leri gelmez — `@MockBean` kullan.
