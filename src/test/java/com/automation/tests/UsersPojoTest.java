package com.automation.tests;

import com.automation.ApiConstants;
import com.automation.models.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;
import static io.restassured.RestAssured.given;

public class UsersPojoTest extends TestBase {

    @Test
    public void testGetAllUsersWithPojo() {
        UsersResponse usersResponse = given()
                .spec(requestSpec)
                .when()
                .get(ApiConstants.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConstants.STATUS_OK)
                .extract()
                .as(UsersResponse.class);

        List<User> users = usersResponse.getUsers();

        Assert.assertNotNull(users, "A lista de usuários não deve ser nula");
        Assert.assertTrue(users.size() >= 2, "Deve ter pelo menos 2 usuários");
        System.out.println("Total de usuários: " + users.size());

        User firstUser = users.get(0);

        Assert.assertEquals(firstUser.getId(), 1, "ID do primeiro usuário incorreto");
        Assert.assertEquals(firstUser.getFirstName(), ApiConstants.USER1_FIRST_NAME, "FirstName incorreto");
        Assert.assertEquals(firstUser.getLastName(), ApiConstants.USER1_LAST_NAME, "LastName incorreto");

        Assert.assertEquals(firstUser.getEmail(), ApiConstants.USER1_EMAIL, "Email incorreto");
        Assert.assertEquals(firstUser.getPhone(), ApiConstants.USER1_PHONE, "Phone incorreto");

        Address firstUserAddress = firstUser.getAddress();
        Assert.assertNotNull(firstUserAddress, "Address não deve ser nulo");
        Assert.assertEquals(firstUserAddress.getAddress(), ApiConstants.USER1_ADDRESS_STREET,
                "Endereço do primeiro usuário incorreto");
        Assert.assertEquals(firstUserAddress.getCity(), ApiConstants.USER1_ADDRESS_CITY,
                "Cidade do primeiro usuário incorreta");
        Assert.assertEquals(firstUserAddress.getState(), ApiConstants.USER1_ADDRESS_STATE,
                "Estado do primeiro usuário incorreto");
        Assert.assertEquals(firstUserAddress.getPostalCode(), ApiConstants.USER1_POSTAL_CODE,
                "CEP do primeiro usuário incorreto");

        Bank firstUserBank = firstUser.getBank();
        Assert.assertNotNull(firstUserBank, "Bank não deve ser nulo");
        Assert.assertEquals(firstUserBank.getCardNumber(), ApiConstants.USER1_BANK_CARD_NUMBER,
                "Número do cartão incorreto");
        Assert.assertEquals(firstUserBank.getCardType(), ApiConstants.USER1_BANK_CARD_TYPE,
                "Tipo do cartão incorreto");
        Assert.assertEquals(firstUserBank.getCurrency(), ApiConstants.USER1_BANK_CURRENCY,
                "Moeda incorreta");
        Assert.assertEquals(firstUserBank.getIban(), ApiConstants.USER1_IBAN,
                "IBAN incorreto");
        Assert.assertEquals(firstUserBank.getCardExpire(), ApiConstants.USER1_EXPIRATION,
                "Data de expiração incorreta");
    }

    @Test
    public void testGetSecondUserWithPojo() {
        UsersResponse usersResponse = given()
                .spec(requestSpec)
                .when()
                .get(ApiConstants.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConstants.STATUS_OK)
                .extract()
                .as(UsersResponse.class);

        User secondUser = usersResponse.getUsers().get(1);

        Assert.assertEquals(secondUser.getId(), 2, "ID do segundo usuário incorreto");
        Assert.assertEquals(secondUser.getFirstName(), ApiConstants.USER2_FIRST_NAME, "FirstName incorreto");
        Assert.assertEquals(secondUser.getLastName(), ApiConstants.USER2_LAST_NAME, "LastName incorreto");
        Assert.assertEquals(secondUser.getEmail(), ApiConstants.USER2_EMAIL, "Email incorreto");
        Assert.assertEquals(secondUser.getPhone(), ApiConstants.USER2_PHONE, "Phone incorreto");

        Address secondAddress = secondUser.getAddress();
        Assert.assertEquals(secondAddress.getAddress(), ApiConstants.USER2_ADDRESS_STREET);
        Assert.assertEquals(secondAddress.getCity(), ApiConstants.USER2_ADDRESS_CITY);
        Assert.assertEquals(secondAddress.getState(), ApiConstants.USER2_ADDRESS_STATE);
        Assert.assertEquals(secondAddress.getPostalCode(), ApiConstants.USER2_POSTAL_CODE);

        Bank secondBank = secondUser.getBank();
        Assert.assertEquals(secondBank.getCardNumber(), ApiConstants.USER2_BANK_CARD_NUMBER);
        Assert.assertEquals(secondBank.getCardType(), ApiConstants.USER2_BANK_CARD_TYPE);
        Assert.assertEquals(secondBank.getCurrency(), ApiConstants.USER2_BANK_CURRENCY);
        Assert.assertEquals(secondBank.getIban(), ApiConstants.USER2_IBAN);

        System.out.println("Second User validated with success!");
    }

    @Test
    public void testAllUsersHaveRequiredFields() {
        UsersResponse usersResponse = given()
                .spec(requestSpec)
                .when()
                .get(ApiConstants.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConstants.STATUS_OK)
                .extract()
                .as(UsersResponse.class);

        List<User> users = usersResponse.getUsers();

        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);

            System.out.println(" Validating each user " + (i + 1) + ": " +
                    user.getFirstName() + " " + user.getLastName());

            Assert.assertTrue(user.getId() > 0,
                    "Usuário " + (i + 1) + ": ID must be positive");
            Assert.assertNotNull(user.getFirstName(),
                    "Usuário " + (i + 1) + ": FirstName should not be null");
            Assert.assertNotNull(user.getLastName(),
                    "Usuário " + (i + 1) + ": LastName should not be null");
            Assert.assertNotNull(user.getEmail(),
                    "Usuário " + (i + 1) + ": Email should not be null");
            Assert.assertTrue(user.getEmail().contains("@"),
                    "Usuário " + (i + 1) + ": Invalid Email: " + user.getEmail());
            Assert.assertNotNull(user.getPhone(),
                    "Usuário " + (i + 1) + ": Phone should not be null");


            Assert.assertNotNull(user.getAddress(),
                    "Usuário " + (i + 1) + ": Address should not be null");
            Assert.assertNotNull(user.getAddress().getAddress(),
                    "Usuário " + (i + 1) + ": Address should not be null");
            Assert.assertNotNull(user.getAddress().getCity(),
                    "Usuário " + (i + 1) + ": City should not be null");


            Assert.assertNotNull(user.getBank(),
                    "Usuário " + (i + 1) + ": Bank should not be null");
            Assert.assertNotNull(user.getBank().getCardNumber(),
                    "Usuário " + (i + 1) + ": Card Number should not be null");
            Assert.assertNotNull(user.getBank().getCurrency(),
                    "Usuário " + (i + 1) + ": Currency should not be null");
        }

        System.out.println("All " + users.size() + " Users validated!");
    }
}