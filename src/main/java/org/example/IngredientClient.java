package org.example;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class IngredientClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    public Response getIngredients() {
        return given()
                .when()
                .get(BASE_URL + "/api/ingredients")
                .then()
                .log().ifError()
                .extract()
                .response();
    }
}