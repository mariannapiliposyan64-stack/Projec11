package org.example.tests;

import org.example.models.common.MessageResponse;
import org.example.models.common.UpdateResponse;
import org.example.models.request.ChangePasswordRequest;
import org.example.models.request.ForgotPasswordRequest;
import org.example.models.request.LoginRequest;
import org.example.models.request.UserRequest;
import org.example.models.response.TokenResponse;
import org.example.models.response.UserResponse;
import org.example.utils.JsonUtils;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;

public class UserAndAuthApiTest extends BaseApiTest {

    private String email;
    private String password;
    private String userId;
    private String token;

    @Test(priority = 1)
    public void testRegisterUserPositive() {
        email = "testng." + uniqueSuffix() + "@example.com";
        password = uniqueStrongPassword();
        UserRequest req = buildValidUserRequest(email, password);

        HttpResponse<String> resp = api.post("/users/register", req);
        Assert.assertEquals(resp.statusCode(), 201, "Body: " + resp.body());

        JSONObject json = JsonUtils.parseObject(resp.body());
        Assert.assertEquals(json.getString("email"), email);

        UserResponse created = JsonUtils.fromJson(resp.body(), UserResponse.class);
        Assert.assertNotNull(created.getId());
        Assert.assertEquals(created.getFirstName(), "John");
        userId = created.getId();
    }

    @Test(priority = 2, dependsOnMethods = "testRegisterUserPositive")
    public void testRegisterDuplicateEmailNegative() {
        UserRequest dup = buildValidUserRequest(email, password);
        HttpResponse<String> resp = api.post("/users/register", dup);
        Assert.assertTrue(resp.statusCode() == 409 || resp.statusCode() == 422, "Got: " + resp.statusCode());
    }

    @Test(priority = 3)
    public void testRegisterWeakPasswordAndInvalidDobNegative() {
        UserRequest weak = buildValidUserRequest("weak." + uniqueSuffix() + "@example.com", "123");
        weak.setDob("2022-01-01");

        HttpResponse<String> resp = api.post("/users/register", weak);
        Assert.assertEquals(resp.statusCode(), 422, "Body: " + resp.body());
    }

    @Test(priority = 4, dependsOnMethods = "testRegisterUserPositive")
    public void testLoginPositiveAndWrongPasswordNegative() {
        HttpResponse<String> badResp = api.post("/users/login", new LoginRequest(email, "WrongPass@1"));
        Assert.assertEquals(badResp.statusCode(), 401);

        HttpResponse<String> okResp = api.post("/users/login", new LoginRequest(email, password));
        Assert.assertEquals(okResp.statusCode(), 200, "Body: " + okResp.body());

        TokenResponse tokenResp = JsonUtils.fromJson(okResp.body(), TokenResponse.class);
        Assert.assertNotNull(tokenResp.getAccessToken());
        Assert.assertEquals(tokenResp.getTokenType().toLowerCase(), "bearer");
        token = tokenResp.getAccessToken();
    }

    @Test(priority = 5, dependsOnMethods = "testLoginPositiveAndWrongPasswordNegative")
    public void testGetMeAndUserByIdPositiveAndUnauthorizedNegative() {
        HttpResponse<String> unauth = api.get("/users/me");
        Assert.assertEquals(unauth.statusCode(), 401);

        HttpResponse<String> meResp = api.get("/users/me", token);
        Assert.assertEquals(meResp.statusCode(), 200);
        UserResponse me = JsonUtils.fromJson(meResp.body(), UserResponse.class);
        Assert.assertEquals(me.getEmail(), email);

        HttpResponse<String> byIdResp = api.get("/users/" + userId, token);
        Assert.assertEquals(byIdResp.statusCode(), 200);
        UserResponse byId = JsonUtils.fromJson(byIdResp.body(), UserResponse.class);
        Assert.assertEquals(byId.getId(), userId);
    }

    @Test(priority = 6, dependsOnMethods = "testLoginPositiveAndWrongPasswordNegative")
    public void testUpdateUserAndRefreshTokenPositive() {
        UserRequest update = buildValidUserRequest(email, password);
        update.setFirstName("UpdatedJohn");
        HttpResponse<String> updResp = api.put("/users/" + userId, update, token);
        Assert.assertEquals(updResp.statusCode(), 200, "Body: " + updResp.body());
        Assert.assertTrue(JsonUtils.fromJson(updResp.body(), UpdateResponse.class).isSuccess());

        HttpResponse<String> updatedUserResp = api.get("/users/" + userId, token);
        Assert.assertEquals(updatedUserResp.statusCode(), 200);
        UserResponse updatedUser = JsonUtils.fromJson(updatedUserResp.body(), UserResponse.class);
        Assert.assertEquals(updatedUser.getFirstName(), update.getFirstName());
        Assert.assertEquals(updatedUser.getAddress().getCity(), update.getAddress().getCity());

        HttpResponse<String> refreshResp = api.get("/users/refresh", token);
        Assert.assertEquals(refreshResp.statusCode(), 200, "Body: " + refreshResp.body());
        TokenResponse refreshed = JsonUtils.fromJson(refreshResp.body(), TokenResponse.class);
        Assert.assertNotNull(refreshed.getAccessToken());
        token = refreshed.getAccessToken();
    }

    @Test(priority = 7, dependsOnMethods = "testUpdateUserAndRefreshTokenPositive")
    public void testChangePasswordPositiveAndMismatchNegative() {
        ChangePasswordRequest mismatch = new ChangePasswordRequest(password, "NewPass#123!Qz", "Different#123!Qz");
        HttpResponse<String> badResp = api.post("/users/change-password", mismatch, token);
        Assert.assertTrue(badResp.statusCode() == 400 || badResp.statusCode() == 422,
                "Got: " + badResp.statusCode() + " -> " + badResp.body());

        String newPass = uniqueStrongPassword();
        ChangePasswordRequest valid = new ChangePasswordRequest(password, newPass, newPass);
        HttpResponse<String> okResp = api.post("/users/change-password", valid, token);
        Assert.assertEquals(okResp.statusCode(), 200, "Body: " + okResp.body());
        Assert.assertTrue(JsonUtils.fromJson(okResp.body(), UpdateResponse.class).isSuccess());
        password = newPass;
    }

    @Test(priority = 8, dependsOnMethods = "testChangePasswordPositiveAndMismatchNegative")
    public void testAdminEndpointsDeniedForCustomerNegative() {
        HttpResponse<String> listUsers = api.get("/users", token);
        Assert.assertTrue(listUsers.statusCode() == 401 || listUsers.statusCode() == 403,
                "Expected 401/403 for non-admin /users, got: " + listUsers.statusCode());

        HttpResponse<String> deleteSelf = api.delete("/users/" + userId, token);
        Assert.assertTrue(deleteSelf.statusCode() == 401 || deleteSelf.statusCode() == 403,
                "Expected 401/403 for non-admin DELETE /users/{id}, got: " + deleteSelf.statusCode());
    }

    @Test(priority = 9, dependsOnMethods = "testAdminEndpointsDeniedForCustomerNegative")
    public void testForgotPasswordAndLogoutPositiveAndAfterLogoutNegative() {
        HttpResponse<String> forgotResp = api.post("/users/forgot-password", new ForgotPasswordRequest(email));
        Assert.assertEquals(forgotResp.statusCode(), 200, "Body: " + forgotResp.body());

        HttpResponse<String> logoutResp = api.get("/users/logout", token);
        Assert.assertEquals(logoutResp.statusCode(), 200, "Body: " + logoutResp.body());
        MessageResponse msg = JsonUtils.fromJson(logoutResp.body(), MessageResponse.class);
        Assert.assertNotNull(msg.getMessage());

        HttpResponse<String> afterLogout = api.get("/users/me", token);
        Assert.assertEquals(afterLogout.statusCode(), 401, "Expected invalidated token to return 401");
    }
}
