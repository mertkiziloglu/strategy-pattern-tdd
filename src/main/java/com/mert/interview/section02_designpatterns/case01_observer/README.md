# Case 01 — Observer (Siparis Olay Veriyolu)

**Problem:** Siparis olusturma sureclerinde farkli sistemlerin (e-posta, SMS, analitik) ayni olaydan haberdar olmasi gerekir. Tipine gore dinleyici kaydedebilen ve yayin yapabilen genel amacli bir event bus yazin. `publish` cagrildiginda sadece o olay tipine abone olan dinleyiciler tetiklenmelidir.

**Imza:**
```java
public interface EventListener<E> {
    void onEvent(E event);
}

public class EventBus {
    public <E> void subscribe(Class<E> eventType, EventListener<E> listener);
    public <E> void publish(E event);
}
```

**Kisitlar:**
- Farkli olay tipleri birbirini tetiklememelidir.
- Ayni olay tipine kayitli birden fazla dinleyici hepsi tetiklenmelidir.
- Abone olma sirasi hicbir dogrulugu bozmamalidir; hepsi mutlaka bilgilendirilir.
- Dinleyiciler kendilerine ulasan olaylari ic alanlarinda biriktirmelidir (test icin).

**Trendyol baglami:** Siparis kaydedildiginde musteriye mail/SMS gonderilir, pazarlama analitigine olay yazilir, depo sistemi tetiklenir. Bu mimari tam olarak observer/event bus ile kurulur.

**Ipuclari:**
- Tip bazinda dinleyici listesini tutmak icin `Map<Class<?>, List<EventListener<?>>>` kullanabilirsiniz.
- `publish` ic tarafinda `event.getClass()` ile kayitli dinleyici listesini bulun.
- Generic cast gerektiginde `@SuppressWarnings("unchecked")` ile tek noktada halledin.

**Nasil calistiririm:**
```bash
mvn -Dtest=EventBusTest test
```
