package com.automation.tests;

import com.automation.ApiConstants;
import com.automation.models.AuthRequest;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;

public class AuthDataDrivenTests extends TestBase {

    @DataProvider(name = "validCredentials")
    public Object[][] getValidCredentials() {
        return new Object[][] {
                {"emilys", "emilyspass"}
        };
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] getInvalidCredentials() {
        return new Object[][] {
                {"usuario1", "senha_errada"},
                {"emilys", "senha_incorreta"},
                {"admin", "admin123"},
                {"test", "test123"}
        };
    }

    @DataProvider(name = "edgeCases")
    public Object[][] getEdgeCases() {
        return new Object[][] {
                {"", "emilyspass"},
                {"emilys", ""},
                {" ", "emilyspass"},
                {"emilys", " "},
                {"emilys", "emilyspass\0"},
                {"<script>alert('xss')</script>", "password"}  // tentativa XSS
        };
    }

    @Test(dataProvider = "validCredentials",
            description = "DDT-001: Login com múltiplas credenciais válidas")
    public void testMultipleValidLogins(String username, String password) {
        System.out.println("Testando login com: " + username);

        AuthRequest request = new AuthRequest(username, password);

        Response response = given()
                .spec(requestSpec)
                .body(request)
                .when()
                .post(ApiConstants.AUTH_LOGIN);

        if (username.equals("emilys") && password.equals("emilyspass")) {
            response.then()
                    .statusCode(ApiConstants.STATUS_OK)
                    .body("username", equalTo(username));
        } else {
            response.then()
                    .statusCode(not(ApiConstants.STATUS_CREATED));
        }

        System.out.println("Teste concluído para: " + username);
    }

    @Test(dataProvider = "invalidCredentials",
            description = "DDT-002: Login com múltiplas credenciais inválidas")
    public void testMultipleInvalidLogins(String username, String password) {
        System.out.println("Testando credenciais inválidas: " + username);

        AuthRequest request = new AuthRequest(username, password);

        given()
                .spec(requestSpec)
                .body(request)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .statusCode(ApiConstants.STATUS_BAD_REQUEST)
                .body("message", equalTo(ApiConstants.ERROR_INVALID_CREDENTIALS));

        System.out.println("✅ Credenciais inválidas tratadas corretamente: " + username);
    }

    @Test(dataProvider = "edgeCases",
            description = "DDT-003: Testes de casos limite/borda")
    public void testEdgeCases(String username, String password) {
        System.out.println("Testando caso limite - username: '" + username + "'");

        AuthRequest request = new AuthRequest(username, password);

        given()
                .spec(requestSpec)
                .body(request)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .statusCode(not(ApiConstants.STATUS_OK)); // Não deve retornar 200

        System.out.println("Caso limite tratado: " + username);
    }

    @Test(description = "DDT-004: Teste de stress - múltiplas requisições")
    public void testMultipleConsecutiveLogins() {
        System.out.println("Executando teste de stress - 5 logins consecutivos");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Tentativa " + i + " de 5");

            given()
                    .spec(requestSpec)
                    .body(new AuthRequest(ApiConstants.VALID_USERNAME, ApiConstants.VALID_PASSWORD))
                    .when()
                    .post(ApiConstants.AUTH_LOGIN)
                    .then()
                    .statusCode(ApiConstants.STATUS_OK);
        }

        System.out.println("Teste de stress concluído com sucesso");
    }
}