package org.example.models.request;

public class GuestInvoiceRequest extends InvoiceRequest {
    private String guestEmail;     // JSON: guest_email
    private String guestFirstName; // JSON: guest_first_name
    private String guestLastName;  // JSON: guest_last_name

    public GuestInvoiceRequest() {
    }

    public String getGuestEmail() { return guestEmail; }
    public void setGuestEmail(String guestEmail) { this.guestEmail = guestEmail; }

    public String getGuestFirstName() { return guestFirstName; }
    public void setGuestFirstName(String guestFirstName) { this.guestFirstName = guestFirstName; }

    public String getGuestLastName() { return guestLastName; }
    public void setGuestLastName(String guestLastName) { this.guestLastName = guestLastName; }
}
