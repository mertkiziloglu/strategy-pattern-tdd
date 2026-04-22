# Case 03 — Siparis Durum Makinesi

**Problem:** Bir siparis hayat dongusu boyunca belirli durumlar arasinda gecebilir. `OrderStateMachine` sinifi bu gecislerin gecerliligini kontrol etmeli, gecerli ise yeni durumu dondurmeli, gecersiz ise aciklayici bir mesaj ile `IllegalStateTransitionException` firlatmalidir. Ayrica bir gecisin uygulanmadan onizlenebilmesi icin `canTransition` metodu bulunur.

**Imza:**
```java
public OrderStatus transition(OrderStatus from, OrderStatus to)
public boolean canTransition(OrderStatus from, OrderStatus to)
```

**Kurallar (gecerli gecisler):**
- `CREATED -> PAID`
- `CREATED -> CANCELLED`
- `PAID -> PREPARING`
- `PAID -> CANCELLED`
- `PREPARING -> SHIPPED`
- `SHIPPED -> DELIVERED`
- `DELIVERED -> RETURNED`
- Bunlarin disindaki tum gecisler gecersizdir ve `IllegalStateTransitionException` firlatmalidir.
- `from == to` gecisi gecersizdir (ornek: `PAID -> PAID`).

**Trendyol baglami:** Trendyol siparis akisi odeme, hazirlanma, kargolanma, teslimat ve iade asamalarindan gecer. Yanlis gecisler (ornegin teslim edilmemis bir urunun iade edilmesi) siparis operasyonunu bozar. State machine, bu gecislerin merkezi ve kolay test edilir sekilde tutulmasini saglar.

**Ipuclari:**
- Gecerli gecisleri `Map<OrderStatus, Set<OrderStatus>>` veya `EnumMap` ile tutmak temiz olur.
- `IllegalStateTransitionException` mesajinda hem `from` hem `to` yazilsin ki hata ayiklama kolay olsun.
- Parametreli test (`@ParameterizedTest` + `@MethodSource`) tum gecerli gecis matrisini tek seferde dogrular.

**Nasil calistiririm:**
```bash
mvn -Dtest=OrderStateMachineTest test
```
