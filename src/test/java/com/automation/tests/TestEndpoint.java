package com.automation.tests;

import com.automation.ApiConstants;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

    public class TestEndpoint extends TestBase {

        @Test
        public void testGetAllUsersSimple() {
            RestAssured.baseURI = "http://dummyjson.com";

            given()
                    .contentType("application/json")
                    .accept("application/json")
                    .when()
                    .get("/test")
                    .then()
                    .statusCode(ApiConstants.STATUS_OK)
                    .time(lessThan(2000L))
                    .body("status", equalTo("ok"))
                    .body("method", equalTo("GET"));
        }
    }
