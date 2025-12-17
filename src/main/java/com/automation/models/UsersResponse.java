package com.automation.models;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UsersResponse {
    private List<User> users;

    public List<User> getUsers() { return users; }
}
