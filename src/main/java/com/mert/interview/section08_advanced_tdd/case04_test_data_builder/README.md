# Case 04 — Test Data Builder / Object Mother

**TDD Dersi:** Karmaşık test fixture'ları için **Test Data Builder** ve **Object Mother** pattern'leri. Okunabilir, bakım-dostu testlerin anahtarı.

**Problem:** Domain modelimiz (`Order`, `Customer`, `Address`, `OrderItem`) çok alanlı. Her testte constructor'ı baştan doldurmak gürültü yaratır ve gerçek test niyetini gizler.

## Önce vs. Sonra

**Önce (verbose):**
```java
Order order = new Order(
    "o-1",
    new Customer("c-1", "Ayse", "ayse@example.com",
        new Address("Barbaros Mah.", "Istanbul", "34000", "TR"), false),
    List.of(new OrderItem("SKU-1", "Kitap", 2, new BigDecimal("10.00"))),
    BigDecimal.ZERO,
    Instant.parse("2026-01-01T00:00:00Z")
);
```

**Sonra (builder + mother):**
```java
Order order = anOrder()
    .withItem(new OrderItem("SKU-1","Kitap",2,new BigDecimal("10.00")))
    .build();

Order vipOrder = OrderMother.vipCustomer();
```

**İmzalar:**
- `AddressTestDataBuilder anAddress().withCity(...).build()`
- `CustomerTestDataBuilder aCustomer().asVip().build()`
- `OrderTestDataBuilder anOrder().withItem(...).withDiscount(...).build()`
- `OrderMother.simple() / .withTwoItems() / .withDiscount() / .vipCustomer()`

## Adım adım rehber

1. **Defaults:** Her builder'ın field'ları için mantıklı default değer yerleştir (constructor yerine field initializer veya static factory).
2. **Fluent `with*`:** Her `with*()` `this` döner — chain edilebilirlik şart.
3. **`build()`:** Sonunda immutable record yaratır.
4. **OrderMother:** "Hazır senaryolar" — örn `withTwoItems()` iki `OrderItem` ile `anOrder()`'ı çağırır.
5. Testlerde builder ve mother'ı YAN YANA kullan: builder detay ayar için, mother sık-kullanılan profil için.

## Ne zaman hangisi?

- **Builder:** Her test kendine özgü bir varyant ister → builder ile özelleştir.
- **Object Mother:** Aynı "profil" birden çok testte tekrarlıyor → mother'a koy.
- İkisi birlikte: mother default profili döner, testte ihtiyaç olursa builder ile düzeltilir (örn `OrderMother.simple()` yerine `OrderMother.simpleBuilder().withDiscount(...).build()` — opsiyonel).

**İpuçları:**
- `with*()` metodlarından `asVip()` gibi "role" metodları daha okunabilir olabilir.
- Test data koleksiyonlarını immutable kopyalar olarak tutun (`List.copyOf`).

**Nasıl çalıştırırım:**
```
mvn -Dtest=OrderTestDataBuilderTest test
```
