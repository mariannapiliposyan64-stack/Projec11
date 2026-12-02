package org.example.tests;

import org.example.models.enums.ContactStatus;
import org.example.models.request.ContactRequest;
import org.example.models.request.ContactRequestAuthenticated;
import org.example.models.request.ContactStatusRequest;
import org.example.models.response.ContactResponse;
import org.example.models.response.ContactResponseAuthenticated;
import org.example.models.response.TokenResponse;
import org.example.utils.JsonUtils;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;

public class ContactApiTest extends BaseApiTest {

    @Test(priority = 1)
    public void testSendGuestContactMessagePositive() {
        ContactRequest req = new ContactRequest(
                "John Doe",
                "john." + uniqueSuffix() + "@example.com",
                "Website inquiry",
                "Everything works smoothly except checkout page layout."
        );
        HttpResponse<String> resp = api.post("/messages", req);
        Assert.assertEquals(resp.statusCode(), 200, "Body: " + resp.body());

        JSONObject json = JsonUtils.parseObject(resp.body());
        Assert.assertTrue(json.has("id"));
        Assert.assertEquals(json.getString("status"), "NEW");

        ContactResponse created = JsonUtils.fromJson(resp.body(), ContactResponse.class);
        Assert.assertNotNull(created.getId());
        Assert.assertEquals(created.getSubject(), req.getSubject());
    }

    @Test(priority = 2)
    public void testSendAuthenticatedContactMessagePositive() {
        TokenResponse auth = registerAndLoginFreshUser("msg." + uniqueSuffix() + "@example.com", uniqueStrongPassword());
        ContactRequestAuthenticated req = new ContactRequestAuthenticated(
                "Authenticated User",
                "Order support",
                "Checking my recent order delivery status."
        );
        HttpResponse<String> resp = api.post("/messages", req, auth.getAccessToken());
        Assert.assertEquals(resp.statusCode(), 200, "Body: " + resp.body());

        ContactResponseAuthenticated created = JsonUtils.fromJson(resp.body(), ContactResponseAuthenticated.class);
        Assert.assertNotNull(created.getId());

        HttpResponse<String> myMsgs = api.get("/messages", auth.getAccessToken());
        Assert.assertEquals(myMsgs.statusCode(), 200);
    }

    @Test(priority = 3)
    public void testSendContactMessageValidationNegative() {
        String over250 = "a".repeat(260);
        ContactRequest invalid = new ContactRequest("John", null, "", over250);

        HttpResponse<String> resp = api.post("/messages", invalid);
        Assert.assertTrue(resp.statusCode() == 422 || resp.statusCode() == 400,
                "Expected 422 or 400 for invalid contact request, got: " + resp.statusCode());
    }

    @Test(priority = 4)
    public void testGetMessagesAndStatusUnauthorizedNegative() {
        HttpResponse<String> listUnauth = api.get("/messages");
        Assert.assertEquals(listUnauth.statusCode(), 401);

        HttpResponse<String> getOneUnauth = api.get("/messages/nonexistent-id");
        Assert.assertEquals(getOneUnauth.statusCode(), 401);

        ContactStatusRequest statusReq = new ContactStatusRequest(ContactStatus.IN_PROGRESS);
        HttpResponse<String> statusUnauth = api.put("/messages/nonexistent-id/status", statusReq, null);
        Assert.assertEquals(statusUnauth.statusCode(), 401);
    }
}
