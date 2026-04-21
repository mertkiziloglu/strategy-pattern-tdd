package com.mert.strategypatterntdd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Spring Boot giriş noktası (bootstrap class). Uygulamanın başlatıldığı ana sınıftır.
// Bu sınıf, Strategy pattern'in Spring IoC container ile nasıl entegre olduğunun temelidir.
//
// @SpringBootApplication ÜÇ ANNOTATION'I bir arada sağlar:
//   1) @Configuration       -> Bu sınıfı Java tabanlı config sınıfı olarak işaretler.
//   2) @EnableAutoConfiguration -> Spring Boot'un classpath'e göre otomatik konfigürasyonunu aktifleştirir
//                                 (örn. Tomcat, Jackson, MVC ayarları otomatik kurulur).
//   3) @ComponentScan       -> Bu sınıfın bulunduğu paketten (com.mert.strategypatterntdd) başlayarak
//                              tüm alt paketleri tarar ve @Component, @Service, @RestController gibi
//                              stereotype annotation'lı sınıfları BEAN olarak kaydeder.
//
// STRATEGY BEAN'LERİ OTOMATİK KEŞİF:
// Component scan, com.mert.strategypatterntdd.strategy paketindeki PaymentStrategy implementasyonlarını
// (örn. PayPalPaymentStrategy, CreditCardPaymentStrategy gibi @Component/@Service'li sınıfları)
// otomatik olarak Spring container'a bean olarak ekler.
// Ardından PaymentService constructor'ı List<PaymentStrategy> tipinde parametre beklediği için,
// Spring TÜM PaymentStrategy bean'lerini otomatik olarak bu listeye enjekte eder (autowiring by type).
// Böylece yeni bir strateji eklenmesi durumunda Application veya Service sınıflarında HİÇBİR DEĞİŞİKLİK gerekmez;
// sadece yeni @Component'lı sınıf eklemek yeterlidir. Bu, Strategy pattern + DI'ın en güçlü yönüdür.
@SpringBootApplication
public class StrategyPatternTddApplication {

    // main(): JVM tarafından çağrılan standart Java giriş metodu.
    // SpringApplication.run(), embedded Tomcat sunucusunu başlatır, ApplicationContext'i yaratır
    // ve tüm bean'leri (Controller, Service, Strategy'ler) initialize eder.
    public static void main(String[] args) {
        SpringApplication.run(StrategyPatternTddApplication.class, args);
    }
}
