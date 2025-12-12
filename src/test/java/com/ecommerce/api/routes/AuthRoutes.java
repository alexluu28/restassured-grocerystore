package com.ecommerce.api.routes;

import com.ecommerce.api.config.ConfigManager;
import com.ecommerce.api.models.AuthRequest;
import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthRoutes {

    public static String registerAndGetToken() {
        Faker faker = new Faker();

        AuthRequest payload = AuthRequest.builder()
                .clientName("TestClient")
                .clientEmail(faker.internet().emailAddress()) // Unique email every time
                .build();

        Response response = RestAssured
                .given()
                .baseUri(ConfigManager.getBaseUrl())
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/api-clients");

        return response.jsonPath().getString("accessToken");
    }
}