package com.ecommerce.api.routes;

import com.ecommerce.api.config.ConfigManager;
import com.ecommerce.api.models.CartItem;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CartRoutes {

    // 1. Create a fresh cart
    public static String createCart() {
        Response response = RestAssured
                .given()
                .baseUri(ConfigManager.getBaseUrl())
                .when()
                .post("/carts");

        return response.jsonPath().getString("cartId");
    }

    // 2. Add item to that cart
    public static Response addItemToCart(String cartId, int productId, int quantity) {
        CartItem item = CartItem.builder()
                .productId(productId)
                .quantity(quantity)
                .build();

        return RestAssured
                .given()
                .baseUri(ConfigManager.getBaseUrl())
                .contentType(ContentType.JSON)
                .pathParam("cartId", cartId)
                .body(item)
                .when()
                .post("/carts/{cartId}/items");
    }
}