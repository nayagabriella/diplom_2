package org.example;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class IngredientClient extends BaseClient {

    @Step("Получение списка ингредиентов")
    public Response getIngredients() {
        return given()
                .spec(requestSpecification)
                .when()
                .get("/api/ingredients")
                .then()
                .log().ifError()
                .extract()
                .response();
    }
}