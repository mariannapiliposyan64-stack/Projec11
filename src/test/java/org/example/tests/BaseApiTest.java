package org.example.tests;

import com.fasterxml.jackson.core.type.TypeReference;
import org.example.models.common.Address;
import org.example.models.common.PaginatedResponse;
import org.example.models.request.LoginRequest;
import org.example.models.request.UserRequest;
import org.example.models.response.ProductResponse;
import org.example.models.response.TokenResponse;
import org.example.models.response.UserResponse;
import org.example.utils.ApiClient;
import org.example.utils.JsonUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;

import java.net.http.HttpResponse;
import java.util.UUID;

public abstract class BaseApiTest {
    protected ApiClient api;

    @BeforeClass
    public void initClient() {
        api = new ApiClient();
    }

    protected String uniqueSuffix() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

    protected String uniqueStrongPassword() {
        return "TstNg#" + uniqueSuffix() + "!9Qz";
    }

    protected UserRequest buildValidUserRequest(String email, String password) {
        UserRequest user = new UserRequest();
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setEmail(email);
        user.setPassword(password);
        user.setDob("1990-05-15");
        user.setPhone("0987654321");
        user.setAddress(new Address("Street 1", "12", "Amsterdam", "NH", "Netherlands", "1234AA"));
        return user;
    }

    protected TokenResponse registerAndLoginFreshUser(String email, String password) {
        UserRequest req = buildValidUserRequest(email, password);
        HttpResponse<String> regResp = api.post("/users/register", req);
        Assert.assertEquals(regResp.statusCode(), 201, "Expected user registration 201, got: " + regResp.body());
        UserResponse created = JsonUtils.fromJson(regResp.body(), UserResponse.class);
        Assert.assertNotNull(created.getId());

        HttpResponse<String> loginResp = api.post("/users/login", new LoginRequest(email, password));
        Assert.assertEquals(loginResp.statusCode(), 200, "Expected login 200, got: " + loginResp.body());
        return JsonUtils.fromJson(loginResp.body(), TokenResponse.class);
    }

    protected ProductResponse fetchFirstInStockProduct() {
        HttpResponse<String> resp = api.get("/products?page=1");
        Assert.assertEquals(resp.statusCode(), 200);
        PaginatedResponse<ProductResponse> page = JsonUtils.fromJson(
                resp.body(),
                new TypeReference<PaginatedResponse<ProductResponse>>() {}
        );
        Assert.assertNotNull(page.getData());
        Assert.assertFalse(page.getData().isEmpty(), "Expected at least one product");
        return page.getData().stream()
                .filter(p -> Boolean.TRUE.equals(p.getInStock()))
                .findFirst()
                .orElse(page.getData().get(0));
    }
}
