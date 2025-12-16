package com.automation.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Address {
    private String address;
    private String city;
    private String postalCode;
    private String state;

    public String getAddress() { return address; }

    public String getCity() { return city; }

    public String getPostalCode() { return postalCode; }

    public String getState() { return state; }

}

