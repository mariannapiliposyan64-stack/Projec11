package org.example.tests;

import org.example.models.common.ErrorResponse;
import org.example.models.common.MessageResponse;
import org.example.models.request.TotpVerifyRequest;
import org.example.models.response.ImageResponse;
import org.example.models.response.PostcodeLookupResponse;
import org.example.models.response.TokenResponse;
import org.example.models.response.TotpSetupResponse;
import org.example.utils.JsonUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

public class ImagePostcodeReportTotpStreamApiTest extends BaseApiTest {

    @Test(priority = 1)
    public void testGetImagesPositive() {
        HttpResponse<String> resp = api.get("/images");
        Assert.assertEquals(resp.statusCode(), 200);
        List<ImageResponse> images = JsonUtils.fromJsonList(resp.body(), ImageResponse.class);
        Assert.assertFalse(images.isEmpty());
        Assert.assertNotNull(images.get(0).getFileName());
    }

    @Test(priority = 2)
    public void testPostcodeLookupPositiveAndMissingParamsNegative() {
        HttpResponse<String> posResp = api.get("/postcode-lookup", null,
                Map.of("country", "NL", "postcode", "1234AA", "house_number", "12"));
        Assert.assertEquals(posResp.statusCode(), 200, "Body: " + posResp.body());
        PostcodeLookupResponse lookup = JsonUtils.fromJson(posResp.body(), PostcodeLookupResponse.class);
        Assert.assertNotNull(lookup.getCity());
        Assert.assertNotNull(lookup.getStreet());

        HttpResponse<String> negResp = api.get("/postcode-lookup");
        Assert.assertEquals(negResp.statusCode(), 422, "Expected 422 when country & postcode are missing");
    }

    @Test(priority = 3)
    public void testAdminReportsUnauthorizedAndCustomerDeniedNegative() {
        String[] reportPaths = {
                "/reports/total-sales-per-country",
                "/reports/top10-purchased-products",
                "/reports/top10-best-selling-categories",
                "/reports/total-sales-of-years",
                "/reports/average-sales-per-month",
                "/reports/average-sales-per-week",
                "/reports/customers-by-country"
        };

        for (String path : reportPaths) {
            HttpResponse<String> unauth = api.get(path);
            Assert.assertEquals(unauth.statusCode(), 401, "Expected 401 for " + path);
        }

        TokenResponse customer = registerAndLoginFreshUser("rep." + uniqueSuffix() + "@example.com", uniqueStrongPassword());
        HttpResponse<String> forbidden = api.get("/reports/total-sales-per-country", customer.getAccessToken());
        Assert.assertTrue(forbidden.statusCode() == 401 || forbidden.statusCode() == 403,
                "Expected 401/403 for non-admin report access, got: " + forbidden.statusCode());
    }

    @Test(priority = 4)
    public void testTotpSetupPositiveAndInvalidVerifyNegative() {
        HttpResponse<String> setupUnauth = api.post("/totp/setup", null);
        Assert.assertEquals(setupUnauth.statusCode(), 401);

        TokenResponse customer = registerAndLoginFreshUser("totp." + uniqueSuffix() + "@example.com", uniqueStrongPassword());
        HttpResponse<String> setupResp = api.post("/totp/setup", null, customer.getAccessToken());
        Assert.assertEquals(setupResp.statusCode(), 200, "Body: " + setupResp.body());
        TotpSetupResponse totpSetup = JsonUtils.fromJson(setupResp.body(), TotpSetupResponse.class);
        Assert.assertNotNull(totpSetup.getSecret());
        Assert.assertNotNull(totpSetup.getQrCodeUrl());

        HttpResponse<String> verifyInvalid = api.post("/totp/verify",
                new TotpVerifyRequest(customer.getAccessToken(), "000000"),
                customer.getAccessToken());
        Assert.assertEquals(verifyInvalid.statusCode(), 400, "Body: " + verifyInvalid.body());
        ErrorResponse err = JsonUtils.fromJson(verifyInvalid.body(), ErrorResponse.class);
        Assert.assertNotNull(err.getError());
    }

    @Test(priority = 5)
    public void testSalesStreamSsePositive() {
        HttpResponse<String> sseResp = api.getSse("/sales-stream", null,
                Map.of("limit", "2", "interval", "50", "seed", "42"), null);
        Assert.assertEquals(sseResp.statusCode(), 200);
        String body = sseResp.body();
        Assert.assertTrue(body.contains("event: open") || body.contains("data:"),
                "Expected SSE event stream payload, got: " + body);
    }

    @Test(priority = 6)
    public void testMethodNotAllowedNegative() {
        HttpResponse<String> resp = api.delete("/brands", null);
        Assert.assertEquals(resp.statusCode(), 405);
        MessageResponse msg = JsonUtils.fromJson(resp.body(), MessageResponse.class);
        Assert.assertNotNull(msg.getMessage());
    }
}
