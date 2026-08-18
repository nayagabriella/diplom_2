package org.example;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserClient extends BaseClient {

    @Step("Регистрация пользователя")
    public Response register(User user) {
        return given()
                .spec(requestSpecification)
                .body(user)
                .when()
                .post("/api/auth/register")
                .then()
                .log().all()
                .extract()
                .response();
    }

    @Step("Авторизация пользователя")
    public Response login(User user) {
        return given()
                .spec(requestSpecification)
                .body(user)
                .when()
                .post("/api/auth/login")
                .then()
                .log().ifError()
                .extract()
                .response();
    }

    @Step("Удаление пользователя")
    public Response deleteUser(String accessToken) {
        return given()
                .spec(requestSpecification)
                .header("authorization", accessToken)
                .when()
                .delete("/api/auth/user")
                .then()
                .log().ifError()
                .extract()
                .response();
    }
}