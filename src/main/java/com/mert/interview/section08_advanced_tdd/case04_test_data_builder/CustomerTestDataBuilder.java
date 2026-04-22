package com.mert.interview.section08_advanced_tdd.case04_test_data_builder;

public class CustomerTestDataBuilder {

    // TODO: sensible defaults — "c-1", "Ayse Yilmaz", "ayse@example.com",
    //       AddressTestDataBuilder.anAddress().build(), vip=false
    private String id;
    private String fullName;
    private String email;
    private Address address;
    private boolean vip;

    public static CustomerTestDataBuilder aCustomer() {
        throw new UnsupportedOperationException("TODO: implement factory with defaults");
    }

    public CustomerTestDataBuilder withId(String id) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public CustomerTestDataBuilder withFullName(String fullName) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public CustomerTestDataBuilder withEmail(String email) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public CustomerTestDataBuilder withAddress(Address address) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public CustomerTestDataBuilder asVip() {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public Customer build() {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
