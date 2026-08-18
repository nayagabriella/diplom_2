package org.example;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderClient extends BaseClient {

    @Step("Создание заказа с авторизацией")
    public Response createOrderWithAuth(String accessToken, Order order) {
        return given()
                .spec(requestSpecification)
                .header("authorization", accessToken)
                .body(order)
                .when()
                .post("/api/orders")
                .then()
                .log().ifError()
                .extract()
                .response();
    }

    @Step("Создание заказа без авторизации")
    public Response createOrderWithoutAuth(Order order) {
        return given()
                .spec(requestSpecification)
                .body(order)
                .when()
                .post("/api/orders")
                .then()
                .log().all()
                .extract()
                .response();
    }
}