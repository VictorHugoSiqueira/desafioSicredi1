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
        Assert.assertEquals(firstUser.getFirstName(), "Emily", "FirstName incorreto");
        Assert.assertEquals(firstUser.getLastName(), "Johnson", "LastName incorreto");

        Assert.assertEquals(firstUser.getEmail(), "emily.johnson@x.dummyjson.com", "Email incorreto");
        Assert.assertEquals(firstUser.getPhone(), "+81 965-431-3024", "Phone incorreto");

        Address firstUserAddress = firstUser.getAddress();
        Assert.assertNotNull(firstUserAddress, "Address não deve ser nulo");
        Assert.assertEquals(firstUserAddress.getAddress(), "626 Main Street",
                "Endereço do primeiro usuário incorreto");
        Assert.assertEquals(firstUserAddress.getCity(), "Phoenix",
                "Cidade do primeiro usuário incorreta");
        Assert.assertEquals(firstUserAddress.getState(), "Mississippi",
                "Estado do primeiro usuário incorreto");
        Assert.assertEquals(firstUserAddress.getPostalCode(), "29112",
                "CEP do primeiro usuário incorreto");

        Bank firstUserBank = firstUser.getBank();
        Assert.assertNotNull(firstUserBank, "Bank não deve ser nulo");
        Assert.assertEquals(firstUserBank.getCardNumber(), "3693233511855044",
                "Número do cartão incorreto");
        Assert.assertEquals(firstUserBank.getCardType(), "Diners Club International",
                "Tipo do cartão incorreto");
        Assert.assertEquals(firstUserBank.getCurrency(), "GBP",
                "Moeda incorreta");
        Assert.assertEquals(firstUserBank.getIban(), "GB74MH2UZLR9TRPHYNU8F8",
                "IBAN incorreto");
        Assert.assertEquals(firstUserBank.getCardExpire(), "05/28",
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
        Assert.assertEquals(secondUser.getFirstName(), "Michael", "FirstName incorreto");
        Assert.assertEquals(secondUser.getLastName(), "Williams", "LastName incorreto");
        Assert.assertEquals(secondUser.getEmail(), "michael.williams@x.dummyjson.com", "Email incorreto");
        Assert.assertEquals(secondUser.getPhone(), "+49 258-627-6644", "Phone incorreto");

        Address secondAddress = secondUser.getAddress();
        Assert.assertEquals(secondAddress.getAddress(), "385 Fifth Street");
        Assert.assertEquals(secondAddress.getCity(), "Houston");
        Assert.assertEquals(secondAddress.getState(), "Alabama");
        Assert.assertEquals(secondAddress.getPostalCode(), "38807");

        Bank secondBank = secondUser.getBank();
        Assert.assertEquals(secondBank.getCardNumber(), "3530633803003665");
        Assert.assertEquals(secondBank.getCardType(), "JCB");
        Assert.assertEquals(secondBank.getCurrency(), "USD");
        Assert.assertEquals(secondBank.getIban(), "DE26362283149158045865");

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

    @Test
    public void testGetSingleUserByIdWithPojo() {
        int userId = 1;

        User user = given()
                .spec(requestSpec)
                .pathParam("id", userId)
                .when()
                .get(ApiConstants.USERS_ENDPOINT + "/{id}")
                .then()
                .statusCode(ApiConstants.STATUS_OK)
                .extract()
                .as(User.class);

        Assert.assertEquals(user.getId(), userId);
        Assert.assertEquals(user.getFirstName(), "Emily");
        Assert.assertEquals(user.getLastName(), "Johnson");
        Assert.assertEquals(user.getEmail(), "emily.johnson@x.dummyjson.com");
        Assert.assertEquals(user.getPhone(), "+81 965-431-3024");

        Assert.assertEquals(user.getAddress().getAddress(), "626 Main Street");
        Assert.assertEquals(user.getAddress().getCity(), "Phoenix");

        Assert.assertEquals(user.getBank().getCardNumber(), "3693233511855044");
        Assert.assertEquals(user.getBank().getCardType(), "Diners Club International");

        System.out.println(" User ID " + userId + " Validated with success!");
    }
}