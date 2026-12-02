package org.example.models.request;

import org.example.models.enums.PaymentMethod;
import org.example.models.payment.PaymentDetails;

public class InvoiceRequest {
    private String billingStreet;     // JSON: billing_street (required)
    private String billingCity;       // JSON: billing_city (required)
    private String billingState;      // JSON: billing_state (required)
    private String billingCountry;    // JSON: billing_country (required)
    private String billingPostalCode; // JSON: billing_postal_code (required)
    private PaymentMethod paymentMethod; // JSON: payment_method (required)
    private String cartId;            // JSON: cart_id (required)
    private PaymentDetails paymentDetails; // JSON: payment_details (required)

    public InvoiceRequest() {
    }

    public String getBillingStreet() { return billingStreet; }
    public void setBillingStreet(String billingStreet) { this.billingStreet = billingStreet; }

    public String getBillingCity() { return billingCity; }
    public void setBillingCity(String billingCity) { this.billingCity = billingCity; }

    public String getBillingState() { return billingState; }
    public void setBillingState(String billingState) { this.billingState = billingState; }

    public String getBillingCountry() { return billingCountry; }
    public void setBillingCountry(String billingCountry) { this.billingCountry = billingCountry; }

    public String getBillingPostalCode() { return billingPostalCode; }
    public void setBillingPostalCode(String billingPostalCode) { this.billingPostalCode = billingPostalCode; }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getCartId() { return cartId; }
    public void setCartId(String cartId) { this.cartId = cartId; }

    public PaymentDetails getPaymentDetails() { return paymentDetails; }
    public void setPaymentDetails(PaymentDetails paymentDetails) { this.paymentDetails = paymentDetails; }
}
