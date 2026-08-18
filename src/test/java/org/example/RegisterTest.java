package org.example;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;

import static org.example.UserGenerator.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RegisterTest {
    UserClient userClient = new UserClient();
    String accessToken;

    @Test
    @Description("Создание уникального пользователя")
    public void registerUniqueUser() throws InterruptedException {
        User user = randomUser();
        Response response = userClient.register(user);
        assertEquals(200, response.statusCode());
        assertTrue(response.getBody().asString().contains("\"success\":true"));

        Thread.sleep(2000); // Ждём 2 секунды, пока сервер сохранит пользователя
        Response loginResponse = userClient.login(user);
        accessToken = loginResponse.getBody().asString().contains("accessToken")
                ? loginResponse.jsonPath().getString("accessToken") : null;
    }

    @Test
    @Description("Создание пользователя, который уже зарегистрирован")
    public void registerExistingUser() throws InterruptedException {
        User user = randomUser();
        userClient.register(user);
        Thread.sleep(2000); // Даём серверу время

        Response response = userClient.register(user);
        assertEquals(403, response.statusCode());
        // Безопасная проверка: ищем текст в теле ответа (работает и для JSON, и для HTML)
        assertTrue(response.getBody().asString().contains("User already exists"));

        Response loginResponse = userClient.login(user);
        accessToken = loginResponse.getBody().asString().contains("accessToken")
                ? loginResponse.jsonPath().getString("accessToken") : null;
    }

    @Test
    @Description("Создание пользователя без email")
    public void registerUserWithoutEmail() {
        User user = userWithoutEmail();
        Response response = userClient.register(user);
        assertEquals(403, response.statusCode());
        assertTrue(response.getBody().asString().contains("Email, password and name are required fields"));
    }

    @Test
    @Description("Создание пользователя без пароля")
    public void registerUserWithoutPassword() {
        User user = userWithoutPassword();
        Response response = userClient.register(user);
        assertEquals(403, response.statusCode());
        assertTrue(response.getBody().asString().contains("Email, password and name are required fields"));
    }

    @Test
    @Description("Создание пользователя без имени")
    public void registerUserWithoutName() {
        User user = userWithoutName();
        Response response = userClient.register(user);
        assertEquals(403, response.statusCode());
        assertTrue(response.getBody().asString().contains("Email, password and name are required fields"));
    }

    @After
    public void cleanUp() {
        if (accessToken != null) {
            userClient.deleteUser(accessToken);
        }
    }
}