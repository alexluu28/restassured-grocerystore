package com.ecommerce.api.routes;

import com.ecommerce.api.config.ConfigManager;
import com.ecommerce.api.models.OrderRequest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class OrderRoutes {

    public static Response placeOrder(String token, String cartId, String customerName) {
        OrderRequest order = OrderRequest.builder()
                .cartId(cartId)
                .customerName(customerName)
                .build();

        return RestAssured
                .given()
                .baseUri(ConfigManager.getBaseUrl())
                .header("Authorization", "Bearer " + token) // Auth required here
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post("/orders");
    }

    public static Response getOrder(String token, String orderId) {
        return RestAssured
                .given()
                .baseUri(ConfigManager.getBaseUrl())
                .header("Authorization", "Bearer " + token)
                .pathParam("orderId", orderId)
                .when()
                .get("/orders/{orderId}");
    }

    public static Response cancelOrder(String token, String orderId) {
        return RestAssured.given()
                .baseUri(ConfigManager.getBaseUrl())
                .header("Authorization", "Bearer" + token)
                .contentType(ContentType.JSON)
                .pathParam("orderId",orderId)
                .when()
                .put("/orders/{orderId}/cancel");
    }
}