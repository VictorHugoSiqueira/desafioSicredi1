package com.automation.utils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "userData")
    public Object[][] getUserData() {
        return new Object[][] {
                {"User1", "user1@test.com", "male", "active"},
                {"User2", "user2@test.com", "female", "inactive"},
                {"User3", "user3@test.com", "male", "active"}
        };
    }

    @DataProvider(name = "invalidUsers")
    public Object[][] getInvalidUserData() {
        return new Object[][] {
                {"", "invalid@test.com", "male", "active"},
                {"User4", "invalid-email", "male", "active"},
                {"User5", "user5@test.com", "invalid", "active"}
        };
    }
}