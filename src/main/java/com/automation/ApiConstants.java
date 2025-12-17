package com.automation;

public class ApiConstants {

    public static final String BASE_URL = "https://dummyjson.com";

    // Endpoints
    public static final String USERS_ENDPOINT = "/users";
    public static final String AUTH_LOGIN = "/auth/login";
    public static final String AUTH_PRODUCTS = "/auth/products";
    public static final String PRODUCTS_ADD = "/products/add";
    public static final String PRODUCTS_ENDPOINT = "/products";
    public static final String PRODUCT_BY_ID_ENDPOINT = "/products/{id}";

    // Status Codes
    public static final int STATUS_OK = 200;
    public static final int STATUS_CREATED = 201;
    public static final int STATUS_BAD_REQUEST = 400;
    public static final int STATUS_NOT_FOUND = 404;
    public static final int STATUS_UNAUTHORIZED = 401;

    // Test Data - First User
    public static final int USER1_ID = 1;
    public static final String USER1_FIRST_NAME = "Emily";
    public static final String USER1_LAST_NAME = "Johnson";
    public static final String USER1_EMAIL = "emily.johnson@x.dummyjson.com";
    public static final String USER1_PHONE = "+81 965-431-3024";
    public static final String USER1_ADDRESS_STREET = "626 Main Street";
    public static final String USER1_ADDRESS_CITY = "Phoenix";
    public static final String USER1_ADDRESS_STATE = "Mississippi";
    public static final String USER1_BANK_CARD_NUMBER = "3693233511855044";
    public static final String USER1_BANK_CARD_TYPE = "Diners Club International";
    public static final String USER1_BANK_CURRENCY = "GBP";
    public static final String USER1_POSTAL_CODE = "29112";
    public static final String USER1_IBAN = "GB74MH2UZLR9TRPHYNU8F8";
    public static final String USER1_EXPIRATION = "05/28";

    // Test Data - Second User
    public static final int USER2_ID = 2;
    public static final String USER2_FIRST_NAME = "Michael";
    public static final String USER2_LAST_NAME = "Williams";
    public static final String USER2_EMAIL = "michael.williams@x.dummyjson.com";
    public static final String USER2_PHONE = "+49 258-627-6644";
    public static final String USER2_ADDRESS_STREET = "385 Fifth Street";
    public static final String USER2_ADDRESS_CITY = "Houston";
    public static final String USER2_ADDRESS_STATE = "Alabama";
    public static final String USER2_POSTAL_CODE = "38807";
    public static final String USER2_BANK_CARD_NUMBER = "3530633803003665";
    public static final String USER2_BANK_CARD_TYPE = "JCB";
    public static final String USER2_BANK_CURRENCY = "USD";
    public static final String USER2_IBAN = "DE26362283149158045865";

    // Valid Credentials
    public static final String VALID_USERNAME = "emilys";
    public static final String VALID_PASSWORD = "emilyspass";

    // Invalid Credentials
    public static final String INVALID_USERNAME = "usuario_inexistente";
    public static final String INVALID_PASSWORD = "senha_errada";
    public static final String EMPTY_USERNAME = "";
    public static final String EMPTY_PASSWORD = "";

    // Error Messages
    public static final String ERROR_INVALID_CREDENTIALS = "Invalid credentials";
    public static final String ERROR_JWT = "Invalid/Expired Token!";
}
