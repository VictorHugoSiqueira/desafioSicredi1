package com.automation.utils;

import com.automation.ApiConstants;
import com.automation.models.AuthResponse;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

public class AuthHelper {

    private static String cachedToken = null;
    private static long tokenExpiryTime = 0;


    public static String getAuthToken(String username, String password) {
        if (cachedToken != null && System.currentTimeMillis() < tokenExpiryTime) {
            System.out.println("🔁 Usando token em cache");
            return cachedToken;
        }

        AuthResponse authResponse = login(username, password);
        cachedToken = authResponse.getToken();
        tokenExpiryTime = System.currentTimeMillis() + 3600000;

        return cachedToken;
    }

    /**
     * Realiza login e retorna o objeto AuthResponse completo
     */
    public static AuthResponse login(String username, String password) {
        System.out.println("Realizando login para usuário: " + username);

        AuthResponse authResponse = given()
                .baseUri(com.automation.ApiConstants.BASE_URL)
                .contentType("application/json")
                .accept("application/json")
                .body(new com.automation.models.AuthRequest(username, password))
                .when()
                .post(com.automation.ApiConstants.AUTH_LOGIN)
                .then()
                .statusCode(ApiConstants.STATUS_OK)
                .extract()
                .as(AuthResponse.class);

        System.out.println("Login realizado com sucesso para: " + authResponse.getFirstName());
        return authResponse;
    }

    /**
     * Valida se a resposta de autenticação é válida
     */
    public static void validateAuthResponse(AuthResponse authResponse) {
        Assert.assertNotNull(authResponse, "Resposta de autenticação não pode ser nula");
        Assert.assertTrue(authResponse.getId() > 0, "ID do usuário deve ser positivo");
        Assert.assertNotNull(authResponse.getUsername(), "Username não pode ser nulo");
        Assert.assertNotNull(authResponse.getEmail(), "Email não pode ser nulo");
        Assert.assertTrue(authResponse.getEmail().contains("@"), "Email deve conter @");
        Assert.assertNotNull(authResponse.getFirstName(), "FirstName não pode ser nulo");
        Assert.assertNotNull(authResponse.getLastName(), "LastName não pode ser nulo");
        Assert.assertNotNull(authResponse.getToken(), "Token não pode ser nulo");
        Assert.assertTrue(authResponse.getToken().startsWith("eyJ"),
                "Token deve estar no formato JWT (começar com 'eyJ')");
        Assert.assertNotNull(authResponse.getRefreshToken(), "Refresh token não pode ser nulo");
    }

    /**
     * Limpa o cache do token
     */
    public static void clearTokenCache() {
        cachedToken = null;
        tokenExpiryTime = 0;
        System.out.println("🗑Cache de token limpo");
    }
}