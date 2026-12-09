package org.example.tests;

import com.fasterxml.jackson.core.type.TypeReference;
import org.example.models.common.MessageResponse;
import org.example.models.common.PaginatedResponse;
import org.example.models.common.UpdateResponse;
import org.example.models.request.ProductRequest;
import org.example.models.request.ProductSpecRequest;
import org.example.models.response.BrandResponse;
import org.example.models.response.CategoryResponse;
import org.example.models.response.ImageResponse;
import org.example.models.response.ProductResponse;
import org.example.models.response.ProductSpecResponse;
import org.example.utils.JsonUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

public class ProductApiTest extends BaseApiTest {

    private String existingProductId;
    private String createdProductId;

    @Test(priority = 1)
    public void testGetProductsPaginatedPositive() {
        HttpResponse<String> resp = api.get("/products", null, Map.of("page", "1", "sort", "price,asc"));
        Assert.assertEquals(resp.statusCode(), 200);

        JSONObject root = JsonUtils.parseObject(resp.body());
        Assert.assertEquals(root.getInt("current_page"), 1);
        Assert.assertTrue(root.getJSONArray("data").length() > 0);

        PaginatedResponse<ProductResponse> page = JsonUtils.fromJson(
                resp.body(),
                new TypeReference<PaginatedResponse<ProductResponse>>() {}
        );
        ProductResponse first = page.getData().get(0);
        Assert.assertNotNull(first.getId());
        Assert.assertNotNull(first.getName());
        Assert.assertNotNull(first.getPrice());
        existingProductId = first.getId();
    }

    @Test(priority = 2, dependsOnMethods = "testGetProductsPaginatedPositive")
    public void testGetProductDetailsAndRelatedPositive() {
        HttpResponse<String> resp = api.get("/products/" + existingProductId);
        Assert.assertEquals(resp.statusCode(), 200);
        ProductResponse product = JsonUtils.fromJson(resp.body(), ProductResponse.class);
        Assert.assertEquals(product.getId(), existingProductId);

        HttpResponse<String> relatedResp = api.get("/products/" + existingProductId + "/related");
        Assert.assertEquals(relatedResp.statusCode(), 200);
        List<ProductResponse> related = JsonUtils.fromJsonList(relatedResp.body(), ProductResponse.class);
        Assert.assertNotNull(related);
    }

    @Test(priority = 3)
    public void testGetProductNotFoundNegative() {
        HttpResponse<String> resp = api.get("/products/unknown-product-999");
        Assert.assertEquals(resp.statusCode(), 404);
        MessageResponse msg = JsonUtils.fromJson(resp.body(), MessageResponse.class);
        Assert.assertNotNull(msg.getMessage());
    }

    @Test(priority = 4)
    public void testSearchProductsPositiveAndNegative() {
        HttpResponse<String> pos = api.get("/products/search", null, Map.of("q", "Pliers"));
        Assert.assertEquals(pos.statusCode(), 200);
        PaginatedResponse<ProductResponse> posPage = JsonUtils.fromJson(
                pos.body(),
                new TypeReference<PaginatedResponse<ProductResponse>>() {}
        );
        Assert.assertFalse(posPage.getData().isEmpty());

        HttpResponse<String> neg = api.get("/products/search", null, Map.of("q", "zzz_no_such_tool_999"));
        Assert.assertEquals(neg.statusCode(), 200);
        PaginatedResponse<ProductResponse> negPage = JsonUtils.fromJson(
                neg.body(),
                new TypeReference<PaginatedResponse<ProductResponse>>() {}
        );
        Assert.assertTrue(negPage.getData().isEmpty());
    }

    @Test(priority = 5)
    public void testCreateAndUpdateProductPositive() {
        List<BrandResponse> brands = JsonUtils.fromJsonList(api.get("/brands").body(), BrandResponse.class);
        List<CategoryResponse> categories = JsonUtils.fromJsonList(api.get("/categories").body(), CategoryResponse.class);
        List<ImageResponse> images = JsonUtils.fromJsonList(api.get("/images").body(), ImageResponse.class);
        String brandId = brands.get(0).getId();
        String categoryId = categories.get(0).getId();
        String imageId = images.get(0).getId();

        ProductRequest req = new ProductRequest();
        req.setName("Test Wrench " + uniqueSuffix());
        req.setDescription("Automated TestNG test product description.");
        req.setPrice(29.99);
        req.setBrandId(brandId);
        req.setCategoryId(categoryId);
        req.setProductImageId(imageId);
        req.setIsLocationOffer(false);
        req.setIsRental(false);
        req.setCo2Rating("A");

        HttpResponse<String> createResp = api.post("/products", req);
        Assert.assertTrue(createResp.statusCode() == 200 || createResp.statusCode() == 201,
                "Unexpected status: " + createResp.statusCode() + " -> " + createResp.body());

        ProductResponse created = JsonUtils.fromJson(createResp.body(), ProductResponse.class);
        Assert.assertNotNull(created.getId());
        createdProductId = created.getId();

        ProductRequest patchReq = new ProductRequest();
        patchReq.setPrice(34.50);
        HttpResponse<String> patchResp = api.patch("/products/" + createdProductId, patchReq, null);
        Assert.assertEquals(patchResp.statusCode(), 200, "Body: " + patchResp.body());
        Assert.assertTrue(JsonUtils.fromJson(patchResp.body(), UpdateResponse.class).isSuccess());

        HttpResponse<String> getResp = api.get("/products/" + createdProductId);
        Assert.assertEquals(getResp.statusCode(), 200);
        ProductResponse updated = JsonUtils.fromJson(getResp.body(), ProductResponse.class);
        Assert.assertEquals(updated.getPrice(), patchReq.getPrice());
        Assert.assertNotNull(updated.getBrand());
        Assert.assertEquals(updated.getBrand().getId(), brandId);
        Assert.assertNotNull(updated.getCategory());
        Assert.assertEquals(updated.getCategory().getId(), categoryId);
        Assert.assertNotNull(updated.getProductImage());
        Assert.assertEquals(updated.getProductImage().getId(), imageId);
    }

    @Test(priority = 6)
    public void testCreateProductInvalidPayloadNegative() {
        ProductRequest invalid = new ProductRequest();
        invalid.setName("");
        invalid.setPrice(-5.0);

        HttpResponse<String> resp = api.post("/products", invalid);
        Assert.assertEquals(resp.statusCode(), 422, "Body: " + resp.body());
    }

    @Test(priority = 7, dependsOnMethods = "testCreateAndUpdateProductPositive")
    public void testDeleteProductUnauthorizedNegative() {
        HttpResponse<String> resp = api.delete("/products/" + createdProductId, null);
        Assert.assertEquals(resp.statusCode(), 401);
    }

    @Test(priority = 8, dependsOnMethods = "testGetProductsPaginatedPositive")
    public void testProductSpecsReadAndUnauthorizedWriteNegative() {
        HttpResponse<String> specsResp = api.get("/products/" + existingProductId + "/specs");
        Assert.assertEquals(specsResp.statusCode(), 200);
        List<ProductSpecResponse> specs = JsonUtils.fromJsonList(specsResp.body(), ProductSpecResponse.class);
        Assert.assertNotNull(specs);

        HttpResponse<String> namesResp = api.get("/product-specs/names");
        Assert.assertEquals(namesResp.statusCode(), 200);
        JSONArray namesArr = JsonUtils.parseArray(namesResp.body());
        Assert.assertNotNull(namesArr);

        ProductSpecRequest specReq = new ProductSpecRequest(existingProductId, "Weight", "1.5", "kg");
        HttpResponse<String> unauthSpecResp = api.post("/products/" + existingProductId + "/specs", specReq, null);
        Assert.assertEquals(unauthSpecResp.statusCode(), 401);
    }
}
