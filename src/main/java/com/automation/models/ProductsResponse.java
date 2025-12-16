package com.automation.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductsResponse {

    private List<Product> products;
    private int total;
    private int skip;
    private int limit;

    public List<Product> getProducts() { return products; }

    public int getTotal() { return total; }

    @Override
    public String toString() {
        return "ProductsResponse{" +
                "total=" + total +
                ", skip=" + skip +
                ", limit=" + limit +
                ", productsCount=" + (products != null ? products.size() : 0) +
                '}';
    }
}