package com.mert.interview.section04_concurrency.case01_thread_safe_inventory;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InventoryTest {

    @Test
    @DisplayName("Stok eklendiginde getStock toplam miktari doner")
    void addStockAccumulates() {
        Inventory inventory = new Inventory();
        inventory.addStock("P1", 10);
        inventory.addStock("P1", 5);

        assertThat(inventory.getStock("P1")).isEqualTo(15);
    }

    @Test
    @DisplayName("Bilinmeyen urun icin stok 0")
    void unknownProductIsZero() {
        Inventory inventory = new Inventory();
        assertThat(inventory.getStock("X")).isZero();
    }

    @Test
    @DisplayName("Yeterli stok var ise tryReserve true doner ve stok azalir")
    void reserveHappyPath() {
        Inventory inventory = new Inventory();
        inventory.addStock("P1", 10);

        assertThat(inventory.tryReserve("P1", 3)).isTrue();
        assertThat(inventory.getStock("P1")).isEqualTo(7);
    }

    @Test
    @DisplayName("Stok yetmediginde tryReserve false doner ve stok degismez")
    void reserveRejectsWhenInsufficient() {
        Inventory inventory = new Inventory();
        inventory.addStock("P1", 2);

        assertThat(inventory.tryReserve("P1", 5)).isFalse();
        assertThat(inventory.getStock("P1")).isEqualTo(2);
    }

    @Test
    @DisplayName("Bilinmeyen urunu rezerve etmek false doner")
    void reserveUnknownProductFalse() {
        Inventory inventory = new Inventory();
        assertThat(inventory.tryReserve("Z", 1)).isFalse();
    }

    @Test
    @DisplayName("Negatif veya sifir miktar IllegalArgumentException firlatir")
    void nonPositiveCountThrows() {
        Inventory inventory = new Inventory();

        assertThatThrownBy(() -> inventory.addStock("P1", 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> inventory.addStock("P1", -3))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> inventory.tryReserve("P1", 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> inventory.tryReserve("P1", -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("100 thread 50 adet stoktan 1'er adet rezerve ederse tam 50 basarili olur (oversell yok)")
    void concurrentReserveNoOversell() throws InterruptedException {
        Inventory inventory = new Inventory();
        inventory.addStock("FLASH", 50);

        int threads = 100;
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(threads);
        AtomicInteger success = new AtomicInteger();
        ExecutorService pool = Executors.newFixedThreadPool(threads);

        for (int i = 0; i < threads; i++) {
            pool.submit(() -> {
                try {
                    start.await();
                    if (inventory.tryReserve("FLASH", 1)) {
                        success.incrementAndGet();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            });
        }

        start.countDown();
        assertThat(done.await(5, TimeUnit.SECONDS)).isTrue();
        pool.shutdown();
        assertThat(pool.awaitTermination(5, TimeUnit.SECONDS)).isTrue();

        assertThat(success.get()).isEqualTo(50);
        assertThat(inventory.getStock("FLASH")).isZero();
    }

    @Test
    @DisplayName("Degisken miktarli rezervasyonlarda da toplam asilmaz")
    void concurrentMixedCountsNoOversell() throws InterruptedException {
        Inventory inventory = new Inventory();
        inventory.addStock("MIX", 100);

        int threads = 60;
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(threads);
        AtomicInteger reserved = new AtomicInteger();
        ExecutorService pool = Executors.newFixedThreadPool(threads);

        for (int i = 0; i < threads; i++) {
            int want = (i % 5) + 1; // 1..5
            pool.submit(() -> {
                try {
                    start.await();
                    if (inventory.tryReserve("MIX", want)) {
                        reserved.addAndGet(want);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            });
        }

        start.countDown();
        assertThat(done.await(5, TimeUnit.SECONDS)).isTrue();
        pool.shutdown();
        assertThat(pool.awaitTermination(5, TimeUnit.SECONDS)).isTrue();

        assertThat(reserved.get()).isLessThanOrEqualTo(100);
        assertThat(reserved.get() + inventory.getStock("MIX")).isEqualTo(100);
    }
}
