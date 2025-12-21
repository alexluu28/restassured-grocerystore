package com.ecommerce.api.tests;

import com.ecommerce.api.models.OrderRequest;
import com.ecommerce.api.routes.AuthRoutes;
import com.ecommerce.api.routes.CartRoutes;
import com.ecommerce.api.routes.OrderRoutes;
import com.ecommerce.api.utilities.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class GroceryPurchaseTest {

    private String accessToken;
    private String cartId;
    private String orderId;

    @BeforeClass
    public void setup() {
        // Step 1: Register API Client to get Token
        accessToken = AuthRoutes.registerAndGetToken();
        System.out.println("1. Access Token Generated: " + accessToken);
    }

    @Test(priority = 1, description = "Create a new empty cart")
    public void testCreateCart() {
        // Step 2: Create Cart
        cartId = CartRoutes.createCart();
        System.out.println("2. Cart Created ID: " + cartId);
        Assert.assertNotNull(cartId, "Cart ID should not be null");
    }

    @Test(priority = 2, dependsOnMethods = "testCreateCart", description = "Add Coffee to the cart")
    public void testAddItemToCart() {
        // Step 3: Add Item (Product ID 4643 is 'Coffee' in this API)
        Response response = CartRoutes.addItemToCart(cartId, 4643, 1);

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertTrue(response.jsonPath().getBoolean("created"));
        System.out.println("3. Item added to cart");
    }

    @Test(priority = 3, dependsOnMethods = "testAddItemToCart", description = "Checkout and Place Order", dataProvider = "orderDetails", dataProviderClass = DataProviders.class)
    public void testPlaceOrder(OrderRequest data) {
        // Step 4: Place Order
        Response response = OrderRoutes.placeOrder(accessToken, cartId, data.getCustomerName());
        Assert.assertEquals(response.getStatusCode(), 201, "order not created");
        Assert.assertTrue(response.jsonPath().getBoolean("created"));

        orderId = response.jsonPath().getString("orderId");
        System.out.println("4. Order Placed Successfully! Order ID: " + orderId);
    }

    @Test(priority = 4, dependsOnMethods = "testPlaceOrder", description = "Verify Order exists in DB")
    public void testVerifyOrder() {
        // Step 5: Validation (Get Order Details)
        Response response = OrderRoutes.getOrder(accessToken, orderId);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("id"), orderId);
        Assert.assertEquals(response.jsonPath().getString("customerName"), "priscilla");
        Assert.assertEquals(response.jsonPath().getInt("items[0].quantity"), 1);
        System.out.println("5. Order Verified in System.");
    }
}