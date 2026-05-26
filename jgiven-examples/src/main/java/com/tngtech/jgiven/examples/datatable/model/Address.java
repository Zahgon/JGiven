package com.tngtech.jgiven.examples.datatable.model;

public class Address {

    String street;

    String zipCode;

    String city;

    String state;

    String country;

    private Address() {
        super();
    }

    public static class AddressBuilder {

        Address instance;

        public AddressBuilder street(String street) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AddressBuilder zipCode(String zipCode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AddressBuilder city(String city) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AddressBuilder state(String state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AddressBuilder country(String country) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Address build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static AddressBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStreet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getZipCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCountry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
