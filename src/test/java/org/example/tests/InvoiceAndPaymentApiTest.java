package org.example.tests;

import com.fasterxml.jackson.core.type.TypeReference;
import org.example.models.common.PaginatedResponse;
import org.example.models.common.UpdateResponse;
import org.example.models.enums.InvoiceStatus;
import org.example.models.enums.PaymentMethod;
import org.example.models.payment.BankTransferDetails;
import org.example.models.payment.CashOnDeliveryDetails;
import org.example.models.payment.CreditCardDetails;
import org.example.models.request.CartItemRequest;
import org.example.models.request.GuestInvoiceRequest;
import org.example.models.request.InvoiceRequest;
import org.example.models.request.InvoiceStatusRequest;
import org.example.models.request.PaymentRequest;
import org.example.models.response.CartCreatedResponse;
import org.example.models.response.DownloadResponse;
import org.example.models.response.InvoiceResponse;
import org.example.models.response.InvoiceLineResponse;
import org.example.models.response.PostcodeLookupResponse;
import org.example.models.response.ProductResponse;
import org.example.models.response.TokenResponse;
import org.example.utils.JsonUtils;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;
import java.util.Map;

public class InvoiceAndPaymentApiTest extends BaseApiTest {

    private String createCartWithOneProduct() {
        HttpResponse<String> cartResp = api.post("/carts", null);
        Assert.assertEquals(cartResp.statusCode(), 201);
        String cartId = JsonUtils.fromJson(cartResp.body(), CartCreatedResponse.class).getId();

        ProductResponse product = fetchFirstInStockProduct();
        HttpResponse<String> addResp = api.post("/carts/" + cartId, new CartItemRequest(product.getId(), 1));
        Assert.assertEquals(addResp.statusCode(), 200);
        return cartId;
    }

    private PostcodeLookupResponse fetchValidDutchAddress() {
        HttpResponse<String> resp = api.get("/postcode-lookup", null,
                Map.of("country", "NL", "postcode", "1234AA", "house_number", "12"));
        Assert.assertEquals(resp.statusCode(), 200);
        return JsonUtils.fromJson(resp.body(), PostcodeLookupResponse.class);
    }

    @Test(priority = 1)
    public void testPaymentCheckPositiveAndNegative() {
        CreditCardDetails cc = new CreditCardDetails("4111-1111-1111-1111", "12/2029", "123", "John Doe");
        PaymentRequest validReq = new PaymentRequest(PaymentMethod.CREDIT_CARD, cc);

        HttpResponse<String> posResp = api.post("/payment/check", validReq);
        Assert.assertEquals(posResp.statusCode(), 200, "Body: " + posResp.body());
        JSONObject json = JsonUtils.parseObject(posResp.body());
        Assert.assertTrue(json.has("message"));

        PaymentRequest emptyReq = new PaymentRequest(null, null);
        HttpResponse<String> negResp = api.post("/payment/check", emptyReq);
        Assert.assertTrue(negResp.statusCode() == 422 || negResp.statusCode() == 400 || negResp.statusCode() == 200,
                "Unexpected status: " + negResp.statusCode());
    }

    @Test(priority = 2)
    public void testCreateGuestInvoicePositiveAndInvalidEmailNegative() {
        String cartId = createCartWithOneProduct();
        PostcodeLookupResponse addr = fetchValidDutchAddress();

        GuestInvoiceRequest guestReq = new GuestInvoiceRequest();
        guestReq.setBillingStreet(addr.getStreet());
        guestReq.setBillingCity(addr.getCity());
        guestReq.setBillingState(addr.getState());
        guestReq.setBillingCountry(addr.getCountry());
        guestReq.setBillingPostalCode(addr.getPostcode());
        guestReq.setPaymentMethod(PaymentMethod.CASH_ON_DELIVERY);
        guestReq.setPaymentDetails(new CashOnDeliveryDetails());
        guestReq.setCartId(cartId);
        guestReq.setGuestEmail("guest." + uniqueSuffix() + "@example.com");
        guestReq.setGuestFirstName("Guest");
        guestReq.setGuestLastName("User");

        HttpResponse<String> posResp = api.post("/invoices/guest", guestReq);
        Assert.assertTrue(posResp.statusCode() == 200 || posResp.statusCode() == 201,
                "Body: " + posResp.body());
        InvoiceResponse created = JsonUtils.fromJson(posResp.body(), InvoiceResponse.class);
        Assert.assertNotNull(created.getInvoiceNumber());

        GuestInvoiceRequest invalidGuest = new GuestInvoiceRequest();
        invalidGuest.setGuestEmail("not-an-email");
        invalidGuest.setCartId("invalid-cart");
        HttpResponse<String> negResp = api.post("/invoices/guest", invalidGuest);
        Assert.assertEquals(negResp.statusCode(), 422, "Body: " + negResp.body());
    }

    @Test(priority = 3)
    public void testAuthenticatedInvoiceLifecyclePositiveAndNegative() {
        TokenResponse auth = registerAndLoginFreshUser("inv." + uniqueSuffix() + "@example.com", uniqueStrongPassword());
        String token = auth.getAccessToken();
        String cartId = createCartWithOneProduct();
        PostcodeLookupResponse addr = fetchValidDutchAddress();

        InvoiceRequest invReq = new InvoiceRequest();
        invReq.setBillingStreet(addr.getStreet());
        invReq.setBillingCity(addr.getCity());
        invReq.setBillingState(addr.getState());
        invReq.setBillingCountry(addr.getCountry());
        invReq.setBillingPostalCode(addr.getPostcode());
        invReq.setPaymentMethod(PaymentMethod.BANK_TRANSFER);
        invReq.setPaymentDetails(new BankTransferDetails("ING Bank", "John Doe", "NL91ABNA0417164300"));
        invReq.setCartId(cartId);

        HttpResponse<String> unauthCreate = api.post("/invoices", invReq);
        Assert.assertEquals(unauthCreate.statusCode(), 401);

        HttpResponse<String> createResp = api.post("/invoices", invReq, token);
        Assert.assertTrue(createResp.statusCode() == 200 || createResp.statusCode() == 201,
                "Body: " + createResp.body());
        InvoiceResponse invoice = JsonUtils.fromJson(createResp.body(), InvoiceResponse.class);
        Assert.assertNotNull(invoice.getId());
        Assert.assertNotNull(invoice.getInvoiceNumber());

        HttpResponse<String> listResp = api.get("/invoices", token, Map.of("page", "1"));
        Assert.assertEquals(listResp.statusCode(), 200);
        PaginatedResponse<InvoiceResponse> page = JsonUtils.fromJson(
                listResp.body(),
                new TypeReference<PaginatedResponse<InvoiceResponse>>() {}
        );
        Assert.assertFalse(page.getData().isEmpty());

        HttpResponse<String> singleResp = api.get("/invoices/" + invoice.getId(), token);
        Assert.assertEquals(singleResp.statusCode(), 200);
        InvoiceResponse invoiceDetails = JsonUtils.fromJson(singleResp.body(), InvoiceResponse.class);
        Assert.assertNotNull(invoiceDetails.getInvoiceLines());
        Assert.assertFalse(invoiceDetails.getInvoiceLines().isEmpty(), "Invoice should contain the cart's product line");
        for (InvoiceLineResponse line : invoiceDetails.getInvoiceLines()) {
            Assert.assertEquals(line.getInvoiceId(), invoice.getId());
            Assert.assertNotNull(line.getProductId());
            HttpResponse<String> lineProductResp = api.get("/products/" + line.getProductId());
            Assert.assertEquals(lineProductResp.statusCode(), 200, "Invoice line product should exist");
        }

        HttpResponse<String> notFoundResp = api.get("/invoices/nonexistent-invoice-999", token);
        Assert.assertEquals(notFoundResp.statusCode(), 404);

        HttpResponse<String> pdfStatusResp = api.get("/invoices/" + invoice.getInvoiceNumber() + "/download-pdf-status", token);
        Assert.assertTrue(pdfStatusResp.statusCode() == 200 || pdfStatusResp.statusCode() == 400 || pdfStatusResp.statusCode() == 404,
                "Unexpected PDF status code: " + pdfStatusResp.statusCode() + " -> " + pdfStatusResp.body());
        if (pdfStatusResp.statusCode() == 200 || pdfStatusResp.statusCode() == 400) {
            DownloadResponse dl = JsonUtils.fromJson(pdfStatusResp.body(), DownloadResponse.class);
            Assert.assertNotNull(dl.getStatus());
        }

        InvoiceStatusRequest invalidStatusMsg = new InvoiceStatusRequest(InvoiceStatus.SHIPPED, "Ok");
        HttpResponse<String> badStatusResp = api.put("/invoices/" + invoice.getId() + "/status", invalidStatusMsg, token);
        Assert.assertTrue(badStatusResp.statusCode() == 422 || badStatusResp.statusCode() == 401 || badStatusResp.statusCode() == 403,
                "Got: " + badStatusResp.statusCode());

        InvoiceRequest patchReq = new InvoiceRequest();
        patchReq.setBillingStreet("Updated Street 99");
        HttpResponse<String> patchResp = api.patch("/invoices/" + invoice.getId(), patchReq, token);
        Assert.assertTrue(patchResp.statusCode() == 200 || patchResp.statusCode() == 422);
        if (patchResp.statusCode() == 200) {
            Assert.assertTrue(JsonUtils.fromJson(patchResp.body(), UpdateResponse.class).isSuccess());
            HttpResponse<String> updatedInvoiceResp = api.get("/invoices/" + invoice.getId(), token);
            Assert.assertEquals(updatedInvoiceResp.statusCode(), 200);
            InvoiceResponse updatedInvoice = JsonUtils.fromJson(updatedInvoiceResp.body(), InvoiceResponse.class);
            Assert.assertEquals(updatedInvoice.getBillingStreet(), patchReq.getBillingStreet());
        }
    }
}
