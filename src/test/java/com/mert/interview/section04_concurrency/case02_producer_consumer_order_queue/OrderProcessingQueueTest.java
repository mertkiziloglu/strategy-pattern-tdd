package com.mert.interview.section04_concurrency.case02_producer_consumer_order_queue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderProcessingQueueTest {

    @Test
    @DisplayName("Submit edilen siparis take ile ayni sirada geri alinir")
    void submitThenTake() throws InterruptedException {
        OrderProcessingQueue queue = new OrderProcessingQueue();
        queue.submit(new Order("o1"));
        queue.submit(new Order("o2"));

        assertThat(queue.take().id()).isEqualTo("o1");
        assertThat(queue.take().id()).isEqualTo("o2");
    }

    @Test
    @DisplayName("Null submit NullPointerException firlatir")
    void nullSubmitThrows() {
        OrderProcessingQueue queue = new OrderProcessingQueue();
        assertThatThrownBy(() -> queue.submit(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Shutdown sonrasi submit IllegalStateException firlatir")
    void submitAfterShutdownThrows() {
        OrderProcessingQueue queue = new OrderProcessingQueue();
        queue.shutdown();

        assertThat(queue.isShutdown()).isTrue();
        assertThatThrownBy(() -> queue.submit(new Order("x")))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    @DisplayName("Kuyruk bos iken take bloke olur; submit gelince uyanir")
    void takeBlocksUntilSubmit() throws InterruptedException {
        OrderProcessingQueue queue = new OrderProcessingQueue();
        CountDownLatch took = new CountDownLatch(1);
        AtomicInteger gotId = new AtomicInteger(-1);

        Thread consumer = new Thread(() -> {
            try {
                Order o = queue.take();
                if (o != null) {
                    gotId.set(Integer.parseInt(o.id()));
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                took.countDown();
            }
        });
        consumer.start();

        // Uretici 200ms sonra siparis koyar
        Thread.sleep(200);
        queue.submit(new Order("42"));

        assertThat(took.await(2, TimeUnit.SECONDS)).isTrue();
        assertThat(gotId.get()).isEqualTo(42);
    }

    @Test
    @DisplayName("Graceful shutdown: shutdown sonrasi kuyrukta bekleyenler alinir, sonra null doner")
    void shutdownDrainsThenReturnsNull() throws InterruptedException {
        OrderProcessingQueue queue = new OrderProcessingQueue();
        queue.submit(new Order("a"));
        queue.submit(new Order("b"));
        queue.shutdown();

        assertThat(queue.take().id()).isEqualTo("a");
        assertThat(queue.take().id()).isEqualTo("b");
        assertThat(queue.take()).isNull();
    }

    @Test
    @DisplayName("Coklu producer + coklu consumer: tum siparisler tuketilir")
    void multiProducerMultiConsumerAllProcessed() throws InterruptedException {
        OrderProcessingQueue queue = new OrderProcessingQueue();
        int producers = 4;
        int consumers = 3;
        int perProducer = 50;
        int total = producers * perProducer;

        AtomicInteger consumed = new AtomicInteger();
        ExecutorService prodPool = Executors.newFixedThreadPool(producers);
        ExecutorService consPool = Executors.newFixedThreadPool(consumers);
        CountDownLatch consumersDone = new CountDownLatch(consumers);

        for (int c = 0; c < consumers; c++) {
            consPool.submit(() -> {
                try {
                    while (true) {
                        Order o = queue.take();
                        if (o == null) {
                            break;
                        }
                        consumed.incrementAndGet();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    consumersDone.countDown();
                }
            });
        }

        CountDownLatch producersDone = new CountDownLatch(producers);
        for (int p = 0; p < producers; p++) {
            int pid = p;
            prodPool.submit(() -> {
                for (int i = 0; i < perProducer; i++) {
                    queue.submit(new Order("p" + pid + "-" + i));
                }
                producersDone.countDown();
            });
        }

        assertThat(producersDone.await(5, TimeUnit.SECONDS)).isTrue();
        queue.shutdown();

        assertThat(consumersDone.await(5, TimeUnit.SECONDS)).isTrue();
        prodPool.shutdown();
        consPool.shutdown();
        assertThat(prodPool.awaitTermination(5, TimeUnit.SECONDS)).isTrue();
        assertThat(consPool.awaitTermination(5, TimeUnit.SECONDS)).isTrue();

        assertThat(consumed.get()).isEqualTo(total);
    }
}
