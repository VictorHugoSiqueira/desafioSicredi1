package com.automation.tests;

import com.automation.ApiConstants;
import com.automation.tests.TestBase;
import com.automation.models.ProductsResponse;
import com.automation.utils.AuthHelper;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthProductsTests extends TestBase {

    @Test(description = "Cenário 1: Acesso bem-sucedido com token válido (200 OK)")
    public void testGetProductsWithValidToken() {
        System.out.println("Testando: Acesso bem-sucedido com token válido");

        String validToken = AuthHelper.getAuthToken(
                ApiConstants.VALID_USERNAME,
                ApiConstants.VALID_PASSWORD
        );

        ProductsResponse productsResponse = given()
                .spec(requestSpec)
                .header("Authorization", "Bearer " + validToken)
                .when()
                .get(ApiConstants.AUTH_PRODUCTS)
                .then()
                .log().body()
                .statusCode(ApiConstants.STATUS_OK)
                .body("products", not(empty()))
                .body("total", greaterThan(0))
                .body("products[0].id", equalTo(1))
                .body("products[0].title", equalTo("Essence Mascara Lash Princess"))
                .body("products[0].price", equalTo(9.99f))
                .extract()
                .as(ProductsResponse.class);

        Assert.assertTrue(productsResponse.getTotal() >= 3);
        Assert.assertNotNull(productsResponse.getProducts());
        Assert.assertEquals(productsResponse.getProducts().get(0).getId(), 1);
        Assert.assertEquals(productsResponse.getProducts().get(0).getTitle(), "Essence Mascara Lash Princess");

        System.out.println("Sucesso! Total de produtos: " + productsResponse.getTotal());
        System.out.println("  Primeiro produto: " + productsResponse.getProducts().get(0).getTitle());
    }

    @Test(description = "Cenário 2: Token inválido ou expirado (401 Unauthorized)")
    public void testGetProductsWithInvalidToken() {
        System.out.println("Testando: Token inválido ou expirado");

        String invalidToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJlbWlseXMiLCJlbWFpbCI6ImVtaWx5LmpvaG5zb25AeC5kdW1teWpzb24uY29tIiwiZmlyc3ROYW1lIjoiRW1pbHkiLCJsYXN0TmFtZSI6IkpvaG5zb24iLCJnZW5kZXIiOiJmZW1hbGUiLCJpbWFnZSI6Imh0dHBzOi8vZHVtbXlqc29uLmNvbS9pY29uL2VtaWx5cy8xMjgiLCJpYXQiOjE3NjU5MTI4MTgsImV4cCI6MTc2NTkxNjQxOH0.invalid_signature";

        given()
                .spec(requestSpec)
                .header("Authorization", "Bearer " + invalidToken)
                .when()
                .get(ApiConstants.AUTH_PRODUCTS)
                .then()
                .log().ifError()
                .statusCode(ApiConstants.STATUS_UNAUTHORIZED)
                .body("name", equalTo("JsonWebTokenError"))
                .body("message", containsString(ApiConstants.ERROR_JWT));

        System.out.println("Cenário 401 tratado corretamente.");
    }

    @Test(description = "Cenário 3: Problema de autenticação (403 Forbidden) Enviando token vazio")
    public void testGetProductsWithAuthProblem() {
        System.out.println("Testando: Problema de autenticação - token vazio");

        given()
                .spec(requestSpec)
                .header("Authorization", "Bearer ")
                .when()
                .get(ApiConstants.AUTH_PRODUCTS)
                .then()
                .log().ifError()
                .statusCode(ApiConstants.STATUS_UNAUTHORIZED)
                .body("message", equalTo(ApiConstants.ERROR_JWT));

        System.out.println("Cenário 401 tratado corretamente.");
    }

    @Test(description = "Cenário extra: Acesso sem token (401) - sem header")
    public void testGetProductsWithoutToken() {
        System.out.println("Testando: Acesso sem token");

        given()
                .spec(requestSpec)
                .when()
                .get(ApiConstants.AUTH_PRODUCTS)
                .then()
                .log().ifError()
                .statusCode(ApiConstants.STATUS_UNAUTHORIZED);

        System.out.println("Acesso sem token tratado corretamente.");
    }
}