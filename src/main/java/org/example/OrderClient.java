package org.example;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class OrderClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    public Response createOrderWithAuth(String accessToken, Order order) {
        return given()
                .header("Content-type", "application/json")
                .header("authorization", accessToken)
                .body(order)
                .when()
                .post(BASE_URL + "/api/orders")
                .then()
                .log().ifError()
                .extract()
                .response();
    }

    public Response createOrderWithoutAuth(Order order) {
        return given()
                .header("Content-type", "application/json")
                .body(order)
                .when()
                .post(BASE_URL + "/api/orders")
                .then()
                .log().all()
                .extract()
                .response();
    }
}