package com.automation.tests;

import com.automation.ApiConstants;
import com.automation.models.AuthRequest;
import com.automation.models.AuthResponse;
import com.automation.utils.AuthHelper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthLoginTests extends TestBase {

    private AuthRequest validAuthRequest;

    @BeforeMethod
    public void setupAuthTests() {
        RestAssured.baseURI = ApiConstants.BASE_URL;

        validAuthRequest = new AuthRequest(
                ApiConstants.VALID_USERNAME,
                ApiConstants.VALID_PASSWORD
        );

        System.out.println("Configuração de testes de autenticação concluída");
    }

    @Test(description = "TC-001: Login bem-sucedido com credenciais válidas")
    public void testSuccessfulLogin() {
        System.out.println("Executando: Login bem-sucedido com credenciais válidas");

        Response response = given()
                .spec(requestSpec)
                .body(validAuthRequest)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .log().all()
                .statusCode(ApiConstants.STATUS_OK)
                .contentType("application/json")
                .time(lessThan(5000L))
                .extract()
                .response();

        AuthResponse authResponse = response.as(AuthResponse.class);

        Assert.assertEquals(authResponse.getId(), 1, "ID do usuário incorreto");
        Assert.assertEquals(authResponse.getUsername(), "emilys", "Username incorreto");
        Assert.assertEquals(authResponse.getEmail(), "emily.johnson@x.dummyjson.com", "Email incorreto");
        Assert.assertEquals(authResponse.getFirstName(), "Emily", "FirstName incorreto");
        Assert.assertEquals(authResponse.getLastName(), "Johnson", "LastName incorreto");
        Assert.assertEquals(authResponse.getGender(), "female", "Gender incorreto");

        Assert.assertNotNull(authResponse.getToken(), "Access Token não pode ser nulo");
        Assert.assertNotNull(authResponse.getRefreshToken(), "Refresh Token não pode ser nulo");

        Assert.assertNotNull(authResponse.getToken(), "Token não pode ser nulo");
        Assert.assertTrue(authResponse.getToken().length() > 100, "Token muito curto");
        Assert.assertTrue(authResponse.getToken().startsWith("eyJ"),
                "Token deve começar com 'eyJ' (formato JWT)");

        Assert.assertNotNull(authResponse.getRefreshToken(), "Refresh token não pode ser nulo");
        Assert.assertTrue(authResponse.getRefreshToken().length() > 100, "Refresh token muito curto");

        System.out.println("Login bem-sucedido! Token obtido: " +
                authResponse.getToken().substring(0, 30) + "...");
    }

    @Test(description = "TC-002: Login com credenciais inválidas")
    public void testLoginWithInvalidCredentials() {
        System.out.println(" Executando: Login com credenciais inválidas");

        AuthRequest invalidRequest = new AuthRequest(
                ApiConstants.INVALID_USERNAME,
                ApiConstants.INVALID_PASSWORD
        );

        given()
                .spec(requestSpec)
                .body(invalidRequest)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .log().all()
                .statusCode(ApiConstants.STATUS_BAD_REQUEST)
                .body("message", equalTo(ApiConstants.ERROR_INVALID_CREDENTIALS));

        System.out.println("Login com credenciais inválidas tratado corretamente");
    }

    @Test(description = "TC-003: Login com usuário vazio")
    public void testLoginWithEmptyUsername() {
        System.out.println(" Executando: Login com usuário vazio");

        AuthRequest emptyUsernameRequest = new AuthRequest(
                ApiConstants.EMPTY_USERNAME,
                ApiConstants.VALID_PASSWORD
        );

        given()
                .spec(requestSpec)
                .body(emptyUsernameRequest)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .log().all()
                .statusCode(ApiConstants.STATUS_BAD_REQUEST)
                .body("message", not(emptyOrNullString()));

        System.out.println(" Login com usuário vazio tratado corretamente");
    }

    @Test(description = "TC-004: Login com senha vazia")
    public void testLoginWithEmptyPassword() {
        System.out.println("Executando: Login com senha vazia");

        AuthRequest emptyPasswordRequest = new AuthRequest(
                ApiConstants.VALID_USERNAME,
                ApiConstants.EMPTY_PASSWORD
        );

        given()
                .spec(requestSpec)
                .body(emptyPasswordRequest)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .log().all()
                .statusCode(ApiConstants.STATUS_BAD_REQUEST)
                .body("message", not(emptyOrNullString()));

        System.out.println("Login com senha vazia tratado corretamente");
    }

    @Test(description = "TC-005: Login com JSON mal formatado")
    public void testLoginWithMalformedJson() {
        System.out.println("Executando: Login com JSON mal formatado");

        String malformedJson = "{username: 'emilys', password: 'emilyspass'}";

        given()
                .spec(requestSpec)
                .body(malformedJson)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .log().all()
                .statusCode(ApiConstants.STATUS_BAD_REQUEST);

        System.out.println("JSON mal formatado tratado corretamente");
    }

    @Test(description = "TC-006: Valida estrutura completa da resposta")
    public void testValidateCompleteResponseStructure() {
        System.out.println("Executando: Validação da estrutura da resposta");

        given()
                .spec(requestSpec)
                .body(validAuthRequest)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .statusCode(ApiConstants.STATUS_OK)
                .body("id", notNullValue())
                .body("username", equalTo("emilys"))
                .body("email", containsString("@"))
                .body("firstName", not(emptyOrNullString()))
                .body("lastName", not(emptyOrNullString()))
                .body("gender", anyOf(equalTo("male"), equalTo("female")))
                .body("image", containsString("https://"));

        System.out.println("Estrutura da resposta validada com sucesso");
    }
    @Test(description = "TC-007: Teste com AuthHelper utility")
    public void testAuthHelperUtility() {
        System.out.println("Executando: Teste do AuthHelper");

        AuthResponse authResponse = AuthHelper.login(
                ApiConstants.VALID_USERNAME,
                ApiConstants.VALID_PASSWORD
        );

        AuthHelper.validateAuthResponse(authResponse);

        String token1 = AuthHelper.getAuthToken(
                ApiConstants.VALID_USERNAME,
                ApiConstants.VALID_PASSWORD
        );

        String token2 = AuthHelper.getAuthToken(
                ApiConstants.VALID_USERNAME,
                ApiConstants.VALID_PASSWORD
        );

        Assert.assertEquals(token1, token2, "Tokens devem ser iguais (cache)");
        AuthHelper.clearTokenCache();

        System.out.println("AuthHelper testado com sucesso");
    }

    @Test(description = "TC-008: Login com diferentes métodos de envio")
    public void testLoginWithDifferentMethods() {
        System.out.println("Executando: Login com diferentes métodos de envio");

        given()
                .spec(requestSpec)
                .body(validAuthRequest)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .statusCode(ApiConstants.STATUS_OK);


        System.out.println("Método 2: Usando String JSON");
        String jsonBody = "{\"username\": \"emilys\", \"password\": \"emilyspass\"}";

        given()
                .spec(requestSpec)
                .body(jsonBody)
                .when()
                .post(ApiConstants.AUTH_LOGIN)
                .then()
                .statusCode(ApiConstants.STATUS_OK);

        System.out.println("métodos de envio funcionam corretamente");
    }
}