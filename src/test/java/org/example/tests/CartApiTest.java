package org.example.tests;

import org.example.models.common.MessageResponse;
import org.example.models.request.CartItemRequest;
import org.example.models.response.CartCreatedResponse;
import org.example.models.response.CartItemAddedResponse;
import org.example.models.response.CartItemResponse;
import org.example.models.response.CartResponse;
import org.example.models.response.ProductResponse;
import org.example.utils.JsonUtils;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;

public class CartApiTest extends BaseApiTest {

    private String cartId;
    private String productId;

    @Test(priority = 1)
    public void testCreateCartPositive() {
        HttpResponse<String> resp = api.post("/carts", null);
        Assert.assertEquals(resp.statusCode(), 201, "Body: " + resp.body());

        JSONObject json = JsonUtils.parseObject(resp.body());
        Assert.assertTrue(json.has("id"));

        CartCreatedResponse created = JsonUtils.fromJson(resp.body(), CartCreatedResponse.class);
        Assert.assertNotNull(created.getId());
        cartId = created.getId();
    }

    @Test(priority = 2, dependsOnMethods = "testCreateCartPositive")
    public void testAddItemToCartPositive() {
        ProductResponse product = fetchFirstInStockProduct();
        productId = product.getId();

        CartItemRequest req = new CartItemRequest(productId, 2);
        HttpResponse<String> resp = api.post("/carts/" + cartId, req);
        Assert.assertEquals(resp.statusCode(), 200, "Body: " + resp.body());

        CartItemAddedResponse added = JsonUtils.fromJson(resp.body(), CartItemAddedResponse.class);
        Assert.assertNotNull(added.getResult());
    }

    @Test(priority = 3)
    public void testAddItemToNonExistentCartNegative() {
        ProductResponse product = fetchFirstInStockProduct();
        CartItemRequest req = new CartItemRequest(product.getId(), 1);
        HttpResponse<String> resp = api.post("/carts/nonexistent-cart-999", req);
        Assert.assertEquals(resp.statusCode(), 404);
    }

    @Test(priority = 4, dependsOnMethods = "testCreateCartPositive")
    public void testAddInvalidQuantityToCartNegative() {
        CartItemRequest req = new CartItemRequest(productId, -3);
        HttpResponse<String> resp = api.post("/carts/" + cartId, req);
        Assert.assertTrue(resp.statusCode() == 422 || resp.statusCode() == 400,
                "Expected 422/400 for negative quantity, got: " + resp.statusCode());
    }

    @Test(priority = 5, dependsOnMethods = "testAddItemToCartPositive")
    public void testGetCartPositiveAndNotFoundNegative() {
        HttpResponse<String> pos = api.get("/carts/" + cartId);
        Assert.assertEquals(pos.statusCode(), 200);
        CartResponse cart = JsonUtils.fromJson(pos.body(), CartResponse.class);
        Assert.assertEquals(cart.getId(), cartId);
        Assert.assertNotNull(cart.getCartItems());
        Assert.assertEquals(cart.getCartItems().size(), 1);
        CartItemResponse cartItem = cart.getCartItems().get(0);
        Assert.assertEquals(cartItem.getCartId(), cartId);
        Assert.assertEquals(cartItem.getProductId(), productId);
        Assert.assertNotNull(cartItem.getProduct());
        Assert.assertEquals(cartItem.getProduct().getId(), productId);
        Assert.assertEquals(cartItem.getQuantity(), Integer.valueOf(2));

        HttpResponse<String> neg = api.get("/carts/invalid-cart-id-999");
        Assert.assertEquals(neg.statusCode(), 404);
        MessageResponse msg = JsonUtils.fromJson(neg.body(), MessageResponse.class);
        Assert.assertNotNull(msg.getMessage());
    }

    @Test(priority = 6, dependsOnMethods = "testAddItemToCartPositive")
    public void testUpdateCartQuantityPositive() {
        CartItemRequest req = new CartItemRequest(productId, 3);
        HttpResponse<String> resp = api.put("/carts/" + cartId + "/product/quantity", req, null);
        Assert.assertEquals(resp.statusCode(), 200, "Body: " + resp.body());

        CartItemAddedResponse updated = JsonUtils.fromJson(resp.body(), CartItemAddedResponse.class);
        Assert.assertEquals(updated.getResult(), "item added or updated");

        HttpResponse<String> cartResp = api.get("/carts/" + cartId);
        Assert.assertEquals(cartResp.statusCode(), 200);
        CartResponse cart = JsonUtils.fromJson(cartResp.body(), CartResponse.class);
        Assert.assertEquals(cart.getId(), cartId);
        Assert.assertNotNull(cart.getCartItems());
        Assert.assertEquals(cart.getCartItems().size(), 1);
        Assert.assertEquals(cart.getCartItems().get(0).getProductId(), productId);
        Assert.assertEquals(cart.getCartItems().get(0).getQuantity(), Integer.valueOf(3));
    }

    @Test(priority = 7, dependsOnMethods = "testUpdateCartQuantityPositive")
    public void testDeleteProductFromCartPositiveAndDeleteCartPositive() {
        HttpResponse<String> delProd = api.delete("/carts/" + cartId + "/product/" + productId, null);
        Assert.assertEquals(delProd.statusCode(), 204, "Body: " + delProd.body());

        HttpResponse<String> delCart = api.delete("/carts/" + cartId, null);
        Assert.assertEquals(delCart.statusCode(), 204, "Body: " + delCart.body());

        HttpResponse<String> afterDelete = api.get("/carts/" + cartId);
        Assert.assertEquals(afterDelete.statusCode(), 404);
    }
}
