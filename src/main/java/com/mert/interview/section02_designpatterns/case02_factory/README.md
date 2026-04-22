# Case 02 — Factory (Bildirim Kanali)

**Problem:** Trendyol musterilerine farkli kanallardan bildirim gondermek gerekir: e-posta, SMS, push. Her kanalin ortak bir arayuzu vardir; bir factory sinifi ile tip bilgisi (string) uzerinden dogru kanal orneklenmelidir. Bilinmeyen tip icin `IllegalArgumentException` firlatilmalidir.

**Imza:**
```java
public interface NotificationChannel {
    void send(String recipient, String message);
    String type();
}

public class NotificationChannelFactory {
    public NotificationChannel create(String type);
}
```

**Kisitlar:**
- Desteklenen tipler: `"email"`, `"sms"`, `"push"` (ayni harf duyarliligi beklentisi yok, ornekte kucuk harf varsayin).
- Bilinmeyen tip icin `IllegalArgumentException`; mesaji aciklayici olmali.
- Kanallar gonderilen son `recipient` ve `message` degerlerini bir alanda saklamalidir (test icin).
- `type()` metodu kanala ozgun sabit string dondurur.

**Trendyol baglami:** Kampanya motoru musterinin kanal tercihine gore (mail/SMS/push) tek bir factory cagrisiyla dogru iletici urunu bulup mesaji gonderir.

**Ipuclari:**
- `create` icinde `switch` veya `Map<String, Supplier<NotificationChannel>>` kullanilabilir.
- Arayuzu iki metod ile minimal tutun; test edilebilirligi icin implementasyonlar durum tutar.
- `IllegalArgumentException` mesaji kullanicinin ne gonderdigini icermeli.

**Nasil calistiririm:**
```bash
mvn -Dtest=NotificationChannelFactoryTest test
```
