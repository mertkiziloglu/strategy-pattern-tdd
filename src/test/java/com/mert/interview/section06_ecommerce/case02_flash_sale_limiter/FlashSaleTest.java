package com.mert.interview.section06_ecommerce.case02_flash_sale_limiter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

class FlashSaleTest {

    private static final Instant START = Instant.parse("2026-04-22T10:00:00Z");
    private static final Instant END = Instant.parse("2026-04-22T11:00:00Z");

    private static Clock fixedClock(Instant now) {
        return Clock.fixed(now, ZoneOffset.UTC);
    }

    @Test
    @DisplayName("Satis baslamadiysa NotStarted doner")
    void beforeStartReturnsNotStarted() {
        Clock clock = fixedClock(START.minusSeconds(1));
        FlashSale sale = new FlashSale("p1", 10, 2, START, END, clock);

        FlashSaleResult result = sale.tryPurchase("u1", 1);

        assertThat(result).isInstanceOf(FlashSaleResult.NotStarted.class);
    }

    @Test
    @DisplayName("Satis bittiyse Ended doner")
    void afterEndReturnsEnded() {
        Clock clock = fixedClock(END);
        FlashSale sale = new FlashSale("p1", 10, 2, START, END, clock);

        FlashSaleResult result = sale.tryPurchase("u1", 1);

        assertThat(result).isInstanceOf(FlashSaleResult.Ended.class);
    }

    @Test
    @DisplayName("Gecerli sartlarda satis basarili olur ve stok dusurulur")
    void successReducesStock() {
        Clock clock = fixedClock(START.plusSeconds(10));
        FlashSale sale = new FlashSale("p1", 10, 5, START, END, clock);

        FlashSaleResult first = sale.tryPurchase("u1", 3);

        assertThat(first).isInstanceOfSatisfying(FlashSaleResult.Success.class, s -> {
            assertThat(s.userId()).isEqualTo("u1");
            assertThat(s.quantity()).isEqualTo(3);
            assertThat(s.remainingStock()).isEqualTo(7);
        });
    }

    @Test
    @DisplayName("Stok tukendiyse OutOfStock doner")
    void outOfStock() {
        Clock clock = fixedClock(START.plusSeconds(10));
        FlashSale sale = new FlashSale("p1", 2, 5, START, END, clock);

        sale.tryPurchase("u1", 2);
        FlashSaleResult second = sale.tryPurchase("u2", 1);

        assertThat(second).isInstanceOf(FlashSaleResult.OutOfStock.class);
    }

    @Test
    @DisplayName("Kullanici limiti asilirsa PerUserLimitExceeded doner ve stok dusmez")
    void perUserLimitExceeded() {
        Clock clock = fixedClock(START.plusSeconds(10));
        FlashSale sale = new FlashSale("p1", 100, 2, START, END, clock);

        sale.tryPurchase("u1", 1);
        sale.tryPurchase("u1", 1);
        FlashSaleResult third = sale.tryPurchase("u1", 1);

        assertThat(third).isInstanceOf(FlashSaleResult.PerUserLimitExceeded.class);
    }

    @Test
    @DisplayName("Farkli kullanicilar kendi limitlerine sahiptir")
    void differentUsersHaveOwnLimits() {
        Clock clock = fixedClock(START.plusSeconds(10));
        FlashSale sale = new FlashSale("p1", 100, 2, START, END, clock);

        FlashSaleResult u1First = sale.tryPurchase("u1", 2);
        FlashSaleResult u2First = sale.tryPurchase("u2", 2);

        assertThat(u1First).isInstanceOf(FlashSaleResult.Success.class);
        assertThat(u2First).isInstanceOf(FlashSaleResult.Success.class);
    }

    @Test
    @DisplayName("Yogun eszamanli taleplerde stok asla eksiye dusmez")
    void concurrentHammeringKeepsStockConsistent() throws InterruptedException {
        Clock clock = fixedClock(START.plusSeconds(10));
        int totalStock = 50;
        FlashSale sale = new FlashSale("p1", totalStock, 1, START, END, clock);

        int threads = 200;
        ExecutorService pool = Executors.newFixedThreadPool(32);
        CountDownLatch ready = new CountDownLatch(threads);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(threads);
        AtomicInteger successCount = new AtomicInteger();

        for (int i = 0; i < threads; i++) {
            final String userId = "u" + i;
            pool.submit(() -> {
                try {
                    ready.countDown();
                    start.await();
                    FlashSaleResult r = sale.tryPurchase(userId, 1);
                    if (r instanceof FlashSaleResult.Success) {
                        successCount.incrementAndGet();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            });
        }

        ready.await();
        start.countDown();
        assertThat(done.await(5, TimeUnit.SECONDS)).isTrue();
        pool.shutdownNow();

        assertThat(successCount.get()).isEqualTo(totalStock);
    }
}
