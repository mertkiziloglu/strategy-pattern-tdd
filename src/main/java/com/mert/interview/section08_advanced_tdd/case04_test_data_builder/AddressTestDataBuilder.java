package com.mert.interview.section08_advanced_tdd.case04_test_data_builder;

public class AddressTestDataBuilder {

    // TODO: sensible defaults — "Barbaros Mah.", "Istanbul", "34000", "TR"
    private String street;
    private String city;
    private String postalCode;
    private String country;

    public static AddressTestDataBuilder anAddress() {
        throw new UnsupportedOperationException("TODO: implement factory with defaults");
    }

    public AddressTestDataBuilder withStreet(String street) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public AddressTestDataBuilder withCity(String city) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public AddressTestDataBuilder withPostalCode(String postalCode) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public AddressTestDataBuilder withCountry(String country) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public Address build() {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
