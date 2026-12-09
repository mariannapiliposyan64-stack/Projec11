package org.example.tests;

import org.example.models.request.FavoriteRequest;
import org.example.models.response.FavoriteResponse;
import org.example.models.response.FavoriteWithProductResponse;
import org.example.models.response.ProductResponse;
import org.example.models.response.TokenResponse;
import org.example.utils.JsonUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;
import java.util.List;

public class FavoriteApiTest extends BaseApiTest {

    private String token;
    private String productId;
    private String favoriteId;

    @BeforeClass
    public void setupUser() {
        TokenResponse auth = registerAndLoginFreshUser("fav." + uniqueSuffix() + "@example.com", uniqueStrongPassword());
        token = auth.getAccessToken();
        ProductResponse product = fetchFirstInStockProduct();
        productId = product.getId();
    }

    @Test(priority = 1)
    public void testFavoritesUnauthorizedNegative() {
        HttpResponse<String> getResp = api.get("/favorites");
        Assert.assertEquals(getResp.statusCode(), 401);

        HttpResponse<String> postResp = api.post("/favorites", new FavoriteRequest(productId));
        Assert.assertEquals(postResp.statusCode(), 401);
    }

    @Test(priority = 2)
    public void testAddFavoritePositive() {
        HttpResponse<String> resp = api.post("/favorites", new FavoriteRequest(productId), token);
        Assert.assertTrue(resp.statusCode() == 200 || resp.statusCode() == 201,
                "Unexpected status: " + resp.statusCode() + " -> " + resp.body());

        FavoriteResponse fav = JsonUtils.fromJson(resp.body(), FavoriteResponse.class);
        Assert.assertNotNull(fav.getId());
        Assert.assertEquals(fav.getProductId(), productId);
        favoriteId = fav.getId();
    }

    @Test(priority = 3, dependsOnMethods = "testAddFavoritePositive")
    public void testAddDuplicateFavoriteNegative() {
        HttpResponse<String> resp = api.post("/favorites", new FavoriteRequest(productId), token);
        Assert.assertTrue(resp.statusCode() == 409 || resp.statusCode() == 422,
                "Expected 409 or 422 on duplicate favorite, got: " + resp.statusCode());
    }

    @Test(priority = 4, dependsOnMethods = "testAddFavoritePositive")
    public void testGetFavoritesAndSpecificFavoritePositive() {
        HttpResponse<String> listResp = api.get("/favorites", token);
        Assert.assertEquals(listResp.statusCode(), 200);
        List<FavoriteWithProductResponse> list = JsonUtils.fromJsonList(listResp.body(), FavoriteWithProductResponse.class);
        Assert.assertFalse(list.isEmpty());
        FavoriteWithProductResponse savedFavorite = list.stream()
                .filter(favorite -> favoriteId.equals(favorite.getId()))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Created favorite was not returned in the user's favorites"));
        Assert.assertEquals(savedFavorite.getProductId(), productId);
        Assert.assertNotNull(savedFavorite.getProduct());
        Assert.assertEquals(savedFavorite.getProduct().getId(), productId);

        HttpResponse<String> singleResp = api.get("/favorites/" + favoriteId, token);
        Assert.assertEquals(singleResp.statusCode(), 200);
    }

    @Test(priority = 5, dependsOnMethods = "testGetFavoritesAndSpecificFavoritePositive")
    public void testDeleteFavoritePositiveAndNotFoundNegative() {
        HttpResponse<String> delResp = api.delete("/favorites/" + favoriteId, token);
        Assert.assertEquals(delResp.statusCode(), 204, "Body: " + delResp.body());

        HttpResponse<String> notFoundResp = api.get("/favorites/" + favoriteId, token);
        Assert.assertEquals(notFoundResp.statusCode(), 404);
    }
}
