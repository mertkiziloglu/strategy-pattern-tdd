package com.mert.interview.section04_concurrency.case02_producer_consumer_order_queue;

// TODO: Producer/consumer pattern. BlockingQueue<Order> uzerinde thread-safe yapi.
public class OrderProcessingQueue {

    public void submit(Order o) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    // Kuyruktan bir siparis al. Bos ise bloke ol.
    // shutdown sonrasi kuyruk bosaldiginda null dondur.
    public Order take() throws InterruptedException {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public void shutdown() {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public boolean isShutdown() {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
