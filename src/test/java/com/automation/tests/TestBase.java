package com.automation.tests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeSuite;

public class TestBase {

    protected static RequestSpecification requestSpec;

    @BeforeSuite
    public void setup() {
        RestAssured.baseURI = "https://dummyjson.com";
        RestAssured.basePath = "";

        System.out.println("Base URL configurada: " + RestAssured.baseURI);

        requestSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .build();

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

    }
}