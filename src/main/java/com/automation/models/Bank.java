package com.automation.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Bank {
    private String cardExpire;
    private String cardNumber;
    private String cardType;
    private String currency;
    private String iban;

    public String getCardExpire() { return cardExpire; }

    public String getCardNumber() { return cardNumber; }

    public String getCardType() { return cardType; }

    public String getCurrency() { return currency; }

    public String getIban() { return iban; }
}