package org.example.models.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class InvoiceResponse {
    private String id;
    private String userId;                       // JSON: user_id
    private String invoiceDate;                  // JSON: invoice_date
    private String invoiceNumber;                // JSON: invoice_number
    private String billingStreet;                // JSON: billing_street
    private String billingCity;                  // JSON: billing_city
    private String billingCountry;               // JSON: billing_country
    private String billingState;                 // JSON: billing_state
    private String billingPostalCode;            // JSON: billing_postal_code
    private Double additionalDiscountPercentage; // JSON: additional_discount_percentage
    private Double additionalDiscountAmount;     // JSON: additional_discount_amount
    private Double subtotal;
    private Double total;
    private String status;
    private String statusMessage;                // JSON: status_message
    @JsonProperty("invoicelines")
    private List<InvoiceLineResponse> invoiceLines; // JSON: invoicelines
    private String createdAt;                    // JSON: created_at

    public InvoiceResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(String invoiceDate) { this.invoiceDate = invoiceDate; }

    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public String getBillingStreet() { return billingStreet; }
    public void setBillingStreet(String billingStreet) { this.billingStreet = billingStreet; }

    public String getBillingCity() { return billingCity; }
    public void setBillingCity(String billingCity) { this.billingCity = billingCity; }

    public String getBillingCountry() { return billingCountry; }
    public void setBillingCountry(String billingCountry) { this.billingCountry = billingCountry; }

    public String getBillingState() { return billingState; }
    public void setBillingState(String billingState) { this.billingState = billingState; }

    public String getBillingPostalCode() { return billingPostalCode; }
    public void setBillingPostalCode(String billingPostalCode) { this.billingPostalCode = billingPostalCode; }

    public Double getAdditionalDiscountPercentage() { return additionalDiscountPercentage; }
    public void setAdditionalDiscountPercentage(Double additionalDiscountPercentage) { this.additionalDiscountPercentage = additionalDiscountPercentage; }

    public Double getAdditionalDiscountAmount() { return additionalDiscountAmount; }
    public void setAdditionalDiscountAmount(Double additionalDiscountAmount) { this.additionalDiscountAmount = additionalDiscountAmount; }

    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getStatusMessage() { return statusMessage; }
    public void setStatusMessage(String statusMessage) { this.statusMessage = statusMessage; }

    @JsonProperty("invoicelines")
    public List<InvoiceLineResponse> getInvoiceLines() { return invoiceLines; }
    @JsonProperty("invoicelines")
    public void setInvoiceLines(List<InvoiceLineResponse> invoiceLines) { this.invoiceLines = invoiceLines; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
