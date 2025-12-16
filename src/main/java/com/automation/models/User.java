package com.automation.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Address address;
    private Bank bank;

    public int getId() { return id; }

    @JsonProperty("firstName")
    public String getFirstName() { return firstName; }

    @JsonProperty("lastName")
    public String getLastName() { return lastName; }

    public String getEmail() { return email; }

    public String getPhone() { return phone; }

    public Address getAddress() { return address; }

    public Bank getBank() { return bank; }
}
