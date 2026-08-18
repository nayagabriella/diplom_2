package org.example;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.example.UserGenerator.randomUser;
import static org.junit.Assert.assertEquals;

public class LoginTest {
    UserClient userClient = new UserClient();
    User user;
    String accessToken;

    @Before
    public void setUp() {
        user = randomUser();
        Response registerResponse = userClient.register(user);
        accessToken = registerResponse.jsonPath().getString("accessToken");
    }

    @Test
    @Description("Вход под существующим пользователем")
    public void loginExistingUser() {
        Response response = userClient.login(user);
        assertEquals(true, response.jsonPath().getBoolean("success"));
        assertEquals(200, response.statusCode());
        accessToken = response.jsonPath().getString("accessToken");
    }

    @Test
    @Description("Вход с неверным email")
    public void loginWrongEmail() {
        User wrongEmailUser = new User("wrong@email.com", user.getPassword(), user.getName());
        Response response = userClient.login(wrongEmailUser);
        assertEquals(false, response.jsonPath().getBoolean("success"));
        assertEquals(401, response.statusCode());
        assertEquals("email or password are incorrect", response.jsonPath().getString("message"));
    }

    @Test
    @Description("Вход с неверным паролем")
    public void loginWrongPassword() {
        User wrongPasswordUser = new User(user.getEmail(), "wrongPassword", user.getName());
        Response response = userClient.login(wrongPasswordUser);
        assertEquals(false, response.jsonPath().getBoolean("success"));
        assertEquals(401, response.statusCode());
        assertEquals("email or password are incorrect", response.jsonPath().getString("message"));
    }

    @After
    public void cleanUp() {
        if (accessToken != null) {
            userClient.deleteUser(accessToken);
        }
    }
}