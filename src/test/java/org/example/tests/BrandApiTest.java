package org.example.tests;

import org.example.models.common.MessageResponse;
import org.example.models.common.UpdateResponse;
import org.example.models.request.BrandRequest;
import org.example.models.response.BrandResponse;
import org.example.utils.JsonUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

public class BrandApiTest extends BaseApiTest {

    private String createdBrandId;
    private String createdBrandSlug;

    @Test(priority = 1)
    public void testGetAllBrandsPositive() {
        HttpResponse<String> response = api.get("/brands");
        Assert.assertEquals(response.statusCode(), 200);

        JSONArray jsonArray = JsonUtils.parseArray(response.body());
        Assert.assertTrue(jsonArray.length() > 0, "Expected non-empty JSON array of brands");

        List<BrandResponse> brands = JsonUtils.fromJsonList(response.body(), BrandResponse.class);
        Assert.assertEquals(brands.size(), jsonArray.length());
        Assert.assertNotNull(brands.get(0).getId());
        Assert.assertNotNull(brands.get(0).getName());
        Assert.assertNotNull(brands.get(0).getSlug());
    }

    @Test(priority = 2)
    public void testCreateBrandPositive() {
        String suffix = uniqueSuffix();
        createdBrandSlug = "test-brand-" + suffix;
        BrandRequest request = new BrandRequest("Test Brand " + suffix, createdBrandSlug);

        HttpResponse<String> response = api.post("/brands", request);
        Assert.assertEquals(response.statusCode(), 201, "Body: " + response.body());

        JSONObject json = JsonUtils.parseObject(response.body());
        Assert.assertTrue(json.has("id"));
        Assert.assertEquals(json.getString("slug"), createdBrandSlug);

        BrandResponse created = JsonUtils.fromJson(response.body(), BrandResponse.class);
        Assert.assertNotNull(created.getId());
        Assert.assertEquals(created.getName(), request.getName());
        createdBrandId = created.getId();
    }

    @Test(priority = 3, dependsOnMethods = "testCreateBrandPositive")
    public void testCreateDuplicateBrandNegative() {
        BrandRequest duplicate = new BrandRequest("Duplicate Brand", createdBrandSlug);
        HttpResponse<String> response = api.post("/brands", duplicate);

        Assert.assertTrue(
                response.statusCode() == 409 || response.statusCode() == 422,
                "Expected 409 or 422 for duplicate slug, got: " + response.statusCode() + " -> " + response.body()
        );
        JSONObject errorJson = JsonUtils.parseObject(response.body());
        Assert.assertTrue(errorJson.length() > 0);
    }

    @Test(priority = 4)
    public void testCreateBrandEmptyFieldsNegative() {
        BrandRequest invalid = new BrandRequest("", "");
        HttpResponse<String> response = api.post("/brands", invalid);
        Assert.assertEquals(response.statusCode(), 422, "Body: " + response.body());
    }

    @Test(priority = 5, dependsOnMethods = "testCreateBrandPositive")
    public void testGetBrandByIdPositive() {
        HttpResponse<String> response = api.get("/brands/" + createdBrandId);
        Assert.assertEquals(response.statusCode(), 200);

        BrandResponse brand = JsonUtils.fromJson(response.body(), BrandResponse.class);
        Assert.assertEquals(brand.getId(), createdBrandId);
        Assert.assertEquals(brand.getSlug(), createdBrandSlug);
    }

    @Test(priority = 6)
    public void testGetBrandByIdNotFoundNegative() {
        HttpResponse<String> response = api.get("/brands/nonexistent-brand-99999");
        Assert.assertEquals(response.statusCode(), 404);

        MessageResponse msg = JsonUtils.fromJson(response.body(), MessageResponse.class);
        Assert.assertNotNull(msg.getMessage());
    }

    @Test(priority = 7, dependsOnMethods = "testCreateBrandPositive")
    public void testUpdateBrandPutPositive() {
        String updatedSlug = "updated-" + createdBrandSlug;
        String updatedName = "Updated Brand " + uniqueSuffix();
        BrandRequest updateReq = new BrandRequest(updatedName, updatedSlug);

        HttpResponse<String> response = api.put("/brands/" + createdBrandId, updateReq, null);
        Assert.assertEquals(response.statusCode(), 200, "Body: " + response.body());

        UpdateResponse updateResp = JsonUtils.fromJson(response.body(), UpdateResponse.class);
        Assert.assertTrue(updateResp.isSuccess());

        HttpResponse<String> getResp = api.get("/brands/" + createdBrandId);
        Assert.assertEquals(getResp.statusCode(), 200);
        BrandResponse updated = JsonUtils.fromJson(getResp.body(), BrandResponse.class);
        Assert.assertEquals(updated.getName(), updatedName);
        Assert.assertEquals(updated.getSlug(), updatedSlug);
        createdBrandSlug = updatedSlug;
    }

    @Test(priority = 8, dependsOnMethods = "testCreateBrandPositive")
    public void testPatchBrandPositive() {
        BrandRequest patchReq = new BrandRequest();
        patchReq.setName("Patched Brand " + uniqueSuffix());

        HttpResponse<String> response = api.patch("/brands/" + createdBrandId, patchReq, null);
        Assert.assertEquals(response.statusCode(), 200, "Body: " + response.body());

        UpdateResponse updateResp = JsonUtils.fromJson(response.body(), UpdateResponse.class);
        Assert.assertTrue(updateResp.isSuccess());

        HttpResponse<String> getResp = api.get("/brands/" + createdBrandId);
        Assert.assertEquals(getResp.statusCode(), 200);
        BrandResponse patched = JsonUtils.fromJson(getResp.body(), BrandResponse.class);
        Assert.assertEquals(patched.getName(), patchReq.getName());
        Assert.assertEquals(patched.getSlug(), createdBrandSlug);
    }

    @Test(priority = 9)
    public void testSearchBrandsPositive() {
        HttpResponse<String> response = api.get("/brands/search", null, Map.of("q", "Forge"));
        Assert.assertEquals(response.statusCode(), 200);

        List<BrandResponse> results = JsonUtils.fromJsonList(response.body(), BrandResponse.class);
        Assert.assertFalse(results.isEmpty(), "Expected matching brands for 'Forge'");
    }

    @Test(priority = 10)
    public void testSearchBrandsNoMatchNegative() {
        HttpResponse<String> response = api.get("/brands/search", null, Map.of("q", "zzzz_nonexistent_999"));
        Assert.assertTrue(response.statusCode() == 200 || response.statusCode() == 404);
        if (response.statusCode() == 200) {
            JSONArray arr = JsonUtils.parseArray(response.body());
            Assert.assertEquals(arr.length(), 0);
        }
    }

    @Test(priority = 11, dependsOnMethods = "testCreateBrandPositive")
    public void testDeleteBrandUnauthorizedNegative() {
        HttpResponse<String> response = api.delete("/brands/" + createdBrandId, null);
        Assert.assertEquals(response.statusCode(), 401, "Expected 401 without Admin token");

        MessageResponse msg = JsonUtils.fromJson(response.body(), MessageResponse.class);
        Assert.assertNotNull(msg.getMessage());
    }
}
