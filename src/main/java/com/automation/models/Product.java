package com.automation.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Product {

    private int id;
    private String title;
    private String description;
    private double price;
    private String brand;


    public int getId() { return id; }

    public String getTitle() { return title; }

    public String getDescription() { return description; }

    public double getPrice() { return price; }

    public String getBrand() { return brand; }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                '}';
    }
}