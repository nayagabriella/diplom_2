package org.example;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class UserClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    public Response register(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .log().all() // Логируем запрос
                .when()
                .post(BASE_URL + "/api/auth/register")
                .then()
                .log().all() // Логируем ответ
                .extract()
                .response();
    }

    public Response login(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(BASE_URL + "/api/auth/login")
                .then()
                .log().ifError()
                .extract()
                .response();
    }

    public Response deleteUser(String accessToken) {
        return given()
                .header("Content-type", "application/json")
                .header("authorization", accessToken)
                .when()
                .delete(BASE_URL + "/api/auth/user");
    }
}