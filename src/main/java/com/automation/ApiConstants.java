package com.automation;

public class ApiConstants {

    // Endpoints
    public static final String TEST_ENDPOINT = "/test";
    public static final String GET_USERS_ENDPOINT = "/users";
    public static final String POST_LOGIN_ENDPOINT = "/auth/login";
    public static final String GET_PRODUCTS_ENDPOINT = "/auth/products";
    public static final String POST_PRODUCTS_ADD_ENDPOINT = "/products/add";
    public static final String PRODUCTS_ENDPOINT = "/products";
    public static final String PRODUCTS_BY_ID_ENDPOINT = "/products/{id}";
    public static final String USERS_ENDPOINT = "/users";

    // Status Codes
    public static final int STATUS_OK = 200;
    public static final int STATUS_CREATED = 201;
    public static final int STATUS_NO_CONTENT = 204;
    public static final int STATUS_BAD_REQUEST = 400;
    public static final int STATUS_NOT_FOUND = 404;

    // Headers
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String AUTHORIZATION = "Authorization";

    // Test Data - First User
    public static final int USER1_ID = 1;
    public static final String USER1_FIRST_NAME = "Terry";
    public static final String USER1_LAST_NAME = "Medhurst";
    public static final String USER1_EMAIL = "atuny0@sohu.com";
    public static final String USER1_PHONE = "+63 791 675 8914";
    public static final String USER1_ADDRESS_STREET = "1745 T Street Southeast";
    public static final String USER1_ADDRESS_CITY = "Washington";
    public static final String USER1_ADDRESS_STATE = "DC";
    public static final String USER1_BANK_CARD_NUMBER = "50380955204220685";
    public static final String USER1_BANK_CARD_TYPE = "maestro";
    public static final String USER1_BANK_CURRENCY = "Peso";

    // Test Data - Second User
    public static final int USER2_ID = 2;
    public static final String USER2_FIRST_NAME = "Sheldon";
    public static final String USER2_LAST_NAME = "Quigley";
    public static final String USER2_EMAIL = "hbingley1@plala.or.jp";
    public static final String USER2_PHONE = "+7 813 117 7139";
    public static final String USER2_ADDRESS_STREET = "6007 Applegate Lane";
    public static final String USER2_ADDRESS_CITY = "Louisville";
    public static final String USER2_ADDRESS_STATE = "KY";
    public static final String USER2_BANK_CARD_NUMBER = "5355920631952404";
    public static final String USER2_BANK_CARD_TYPE = "mastercard";
    public static final String USER2_BANK_CURRENCY = "Ruble";
}
