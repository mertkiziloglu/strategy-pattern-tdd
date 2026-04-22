# Case 01 — FizzBuzz (Red → Green → Refactor)

**TDD Dersi:** Katı Red → Green → Refactor disiplini. Kırmızıdan yeşile geçmek için MÜMKÜN OLAN EN KÜÇÜK değişikliği yap; bir sonraki testi yazana kadar daha fazla kod yazma.

**Problem:** Klasik FizzBuzz. 3'ün katı → "Fizz", 5'in katı → "Buzz", 15'in katı → "FizzBuzz", aksi halde sayının string hali.

**İmza:**
```java
public class FizzBuzz {
    public String convert(int n);
}
```

**Adım adım rehber (disiplin bozulmasın):**
1. `step1_returnsNumberAsString` testini yaz (n=1 → "1"). `mvn` çalıştır, **kırmızı** olduğunu gör.
2. `FizzBuzz#convert` içinde sadece `return String.valueOf(n);` yaz. Tekrar çalıştır, **yeşil**.
3. `step2_returnsFizzForThree` testini yaz (n=3 → "Fizz"). **Kırmızı**.
4. En küçük kodla yeşile çevir: `if (n == 3) return "Fizz"; return String.valueOf(n);` — evet, hardcoded! (Triangulation için bu sadece geçici.)
5. `step3_returnsBuzzForFive` testini yaz. **Kırmızı**. Şimdi genelleme yapma zamanı: `if (n % 3 == 0) return "Fizz"; if (n % 5 == 0) return "Buzz"; ...`
6. `step4_returnsFizzBuzzForFifteen` — kırmızı → yeşile. Sıra önemli: FizzBuzz kontrolü Fizz/Buzz'dan önce veya `%15` üzerinden.
7. `step5_handlesMultiples` parametreli testle (6, 9, 10, 20, 30) tüm kuralları doğrular.
8. **Refactor:** tüm testler yeşilken (sadece yeşilken!) if-else zincirini `StringBuilder` yaklaşımına çevirip tekrar çalıştır. Kırmızı çıkarsa geri al.

**İpuçları:**
- Test yoksa kod yazma. Kod testten fazla genelleme içeriyorsa testi eksik yazmışsındır.
- İleri atlamak çok caziptir. Disiplin kur: bir test → en küçük kod → bir sonraki test.
- Refactor ancak tüm testler yeşilken yapılır. Refactor sırasında fonksiyonel değişiklik yasak.

**Nasıl çalıştırırım:**
```
mvn -Dtest=FizzBuzzTest test
```
