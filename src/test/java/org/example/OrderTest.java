package org.example;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.example.UserGenerator.randomUser;
import static org.junit.Assert.assertEquals;

public class OrderTest {
    UserClient userClient = new UserClient();
    OrderClient orderClient = new OrderClient();
    IngredientClient ingredientClient = new IngredientClient();

    String accessToken;
    List<String> validIngredients;

    @Before
    public void setUp() {
        User user = randomUser();
        Response registerResponse = userClient.register(user);
        accessToken = registerResponse.jsonPath().getString("accessToken");

        Response ingredientsResponse = ingredientClient.getIngredients();
        validIngredients = new ArrayList<>();
        // Здесь тоже явно указываем jsonPath().getString() для надежности
        validIngredients.add(ingredientsResponse.jsonPath().getString("data[0]._id"));
        validIngredients.add(ingredientsResponse.jsonPath().getString("data[1]._id"));
    }

    @Test
    @Description("Создание заказа с авторизацией")
    public void createOrderWithAuthorization() {
        Order order = new Order(validIngredients);
        Response response = orderClient.createOrderWithAuth(accessToken, order);
        assertEquals(200, response.statusCode());
        assertEquals(true, response.jsonPath().getBoolean("success"));
    }

    @Test
    @Description("Создание заказа без авторизации")
    public void createOrderWithoutAuthorization() {
        Order order = new Order(validIngredients);
        Response response = orderClient.createOrderWithoutAuth(order);
        // По факту API возвращает 200, хотя в документации указано 401 для неавторизованных
        assertEquals(200, response.statusCode());
    }

    @Test
    @Description("Создание заказа с ингредиентами")
    public void createOrderWithIngredients() {
        Order order = new Order(validIngredients);
        Response response = orderClient.createOrderWithAuth(accessToken, order);
        assertEquals(200, response.statusCode());
        assertEquals(true, response.jsonPath().getBoolean("success"));
    }

    @Test
    @Description("Создание заказа без ингредиентов")
    public void createOrderWithoutIngredients() {
        Order order = new Order(null);
        Response response = orderClient.createOrderWithAuth(accessToken, order);
        assertEquals(400, response.statusCode());
        assertEquals(false, response.jsonPath().getBoolean("success"));
        assertEquals("Ingredient ids must be provided", response.jsonPath().getString("message"));
    }

    @Test
    @Description("Создание заказа с неверным хешем ингредиентов")
    public void createOrderWithWrongIngredients() {
        List<String> wrongIngredients = new ArrayList<>();
        wrongIngredients.add("invalid_hash_12345");
        Order order = new Order(wrongIngredients);
        Response response = orderClient.createOrderWithAuth(accessToken, order);
        assertEquals(500, response.statusCode());
    }

    @After
    public void cleanUp() {
        if (accessToken != null) {
            userClient.deleteUser(accessToken);
        }
    }
}