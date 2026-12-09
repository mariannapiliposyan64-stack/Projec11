package org.example.tests;

import org.example.models.common.MessageResponse;
import org.example.models.common.UpdateResponse;
import org.example.models.request.CategoryRequest;
import org.example.models.response.CategoryResponse;
import org.example.models.response.CategoryTreeResponse;
import org.example.utils.JsonUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

public class CategoryApiTest extends BaseApiTest {

    private String createdCategoryId;
    private String createdCategorySlug;

    private CategoryResponse getCreatedCategory() {
        HttpResponse<String> response = api.get("/categories");
        Assert.assertEquals(response.statusCode(), 200);
        return JsonUtils.fromJsonList(response.body(), CategoryResponse.class).stream()
                .filter(category -> createdCategoryId.equals(category.getId()))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Created category was not returned by the category list"));
    }

    @Test(priority = 1)
    public void testGetCategoriesAndTreePositive() {
        HttpResponse<String> catResp = api.get("/categories");
        Assert.assertEquals(catResp.statusCode(), 200);
        List<CategoryResponse> categories = JsonUtils.fromJsonList(catResp.body(), CategoryResponse.class);
        Assert.assertFalse(categories.isEmpty());

        HttpResponse<String> treeResp = api.get("/categories/tree");
        Assert.assertEquals(treeResp.statusCode(), 200);
        List<CategoryTreeResponse> tree = JsonUtils.fromJsonList(treeResp.body(), CategoryTreeResponse.class);
        Assert.assertFalse(tree.isEmpty());

        HttpResponse<String> singleTreeResp = api.get("/categories/tree/" + tree.get(0).getId());
        Assert.assertEquals(singleTreeResp.statusCode(), 200);
    }

    @Test(priority = 2)
    public void testGetCategoryTreeNotFoundNegative() {
        HttpResponse<String> resp = api.get("/categories/tree/unknown-category-999");
        Assert.assertEquals(resp.statusCode(), 404);
    }

    @Test(priority = 3)
    public void testCreateCategoryPositive() {
        String suffix = uniqueSuffix();
        createdCategorySlug = "test-cat-" + suffix;
        CategoryRequest req = new CategoryRequest("Test Category " + suffix, createdCategorySlug, null);

        HttpResponse<String> resp = api.post("/categories", req);
        Assert.assertEquals(resp.statusCode(), 201, "Body: " + resp.body());

        JSONObject json = JsonUtils.parseObject(resp.body());
        Assert.assertEquals(json.getString("slug"), createdCategorySlug);

        CategoryResponse created = JsonUtils.fromJson(resp.body(), CategoryResponse.class);
        Assert.assertNotNull(created.getId());
        createdCategoryId = created.getId();
    }

    @Test(priority = 4, dependsOnMethods = "testCreateCategoryPositive")
    public void testCreateDuplicateCategoryNegative() {
        CategoryRequest dup = new CategoryRequest("Duplicate Cat", createdCategorySlug, null);
        HttpResponse<String> resp = api.post("/categories", dup);
        Assert.assertTrue(resp.statusCode() == 409 || resp.statusCode() == 422, "Got: " + resp.statusCode());
    }

    @Test(priority = 5)
    public void testCreateInvalidCategoryNegative() {
        CategoryRequest invalid = new CategoryRequest("", "", "non-existent-parent");
        HttpResponse<String> resp = api.post("/categories", invalid);
        Assert.assertEquals(resp.statusCode(), 422, "Body: " + resp.body());
    }

    @Test(priority = 6, dependsOnMethods = "testCreateCategoryPositive")
    public void testUpdateAndPatchCategoryPositive() {
        String newSlug = "upd-" + createdCategorySlug;
        CategoryRequest putReq = new CategoryRequest("Updated Category " + uniqueSuffix(), newSlug, null);
        HttpResponse<String> putResp = api.put("/categories/" + createdCategoryId, putReq, null);
        Assert.assertEquals(putResp.statusCode(), 200, "Body: " + putResp.body());
        Assert.assertTrue(JsonUtils.fromJson(putResp.body(), UpdateResponse.class).isSuccess());
        CategoryResponse updated = getCreatedCategory();
        Assert.assertEquals(updated.getName(), putReq.getName());
        Assert.assertEquals(updated.getSlug(), newSlug);

        CategoryRequest patchReq = new CategoryRequest();
        String patchedName = "Patched Category " + uniqueSuffix();
        patchReq.setName(patchedName);
        HttpResponse<String> patchResp = api.patch("/categories/" + createdCategoryId, patchReq, null);
        Assert.assertEquals(patchResp.statusCode(), 200, "Body: " + patchResp.body());
        Assert.assertTrue(JsonUtils.fromJson(patchResp.body(), UpdateResponse.class).isSuccess());
        CategoryResponse patched = getCreatedCategory();
        Assert.assertEquals(patched.getName(), patchedName);
        Assert.assertEquals(patched.getSlug(), newSlug);
    }

    @Test(priority = 7)
    public void testSearchCategoryPositiveAndNegative() {
        HttpResponse<String> pos = api.get("/categories/search", null, Map.of("q", "Hammer"));
        Assert.assertEquals(pos.statusCode(), 200);
        List<CategoryResponse> found = JsonUtils.fromJsonList(pos.body(), CategoryResponse.class);
        Assert.assertFalse(found.isEmpty());

        HttpResponse<String> neg = api.get("/categories/search", null, Map.of("q", "zzz_no_category_999"));
        Assert.assertTrue(neg.statusCode() == 200 || neg.statusCode() == 404);
        if (neg.statusCode() == 200) {
            JSONArray arr = JsonUtils.parseArray(neg.body());
            Assert.assertEquals(arr.length(), 0);
        }
    }

    @Test(priority = 8, dependsOnMethods = "testCreateCategoryPositive")
    public void testDeleteCategoryUnauthorizedNegative() {
        HttpResponse<String> resp = api.delete("/categories/" + createdCategoryId, null);
        Assert.assertEquals(resp.statusCode(), 401);
        MessageResponse msg = JsonUtils.fromJson(resp.body(), MessageResponse.class);
        Assert.assertNotNull(msg.getMessage());
    }
}
