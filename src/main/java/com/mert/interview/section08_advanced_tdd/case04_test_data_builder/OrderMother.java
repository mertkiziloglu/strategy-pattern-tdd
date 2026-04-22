package com.mert.interview.section08_advanced_tdd.case04_test_data_builder;

public final class OrderMother {

    private OrderMother() {}

    public static Order simple() {
        throw new UnsupportedOperationException("TODO: OrderTestDataBuilder.anOrder().build()");
    }

    public static Order withTwoItems() {
        throw new UnsupportedOperationException("TODO: iki OrderItem ile order olustur");
    }

    public static Order withDiscount() {
        throw new UnsupportedOperationException("TODO: discount = 10.00");
    }

    public static Order vipCustomer() {
        throw new UnsupportedOperationException("TODO: musteriyi aCustomer().asVip().build() ile ayarla");
    }
}
