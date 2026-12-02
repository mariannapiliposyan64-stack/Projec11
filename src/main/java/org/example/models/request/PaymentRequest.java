package org.example.models.request;

import org.example.models.enums.PaymentMethod;
import org.example.models.payment.PaymentDetails;

public class PaymentRequest {
    private PaymentMethod paymentMethod;   // JSON: payment_method
    private PaymentDetails paymentDetails; // JSON: payment_details

    public PaymentRequest() {
    }

    public PaymentRequest(PaymentMethod paymentMethod, PaymentDetails paymentDetails) {
        this.paymentMethod = paymentMethod;
        this.paymentDetails = paymentDetails;
    }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }

    public PaymentDetails getPaymentDetails() { return paymentDetails; }
    public void setPaymentDetails(PaymentDetails paymentDetails) { this.paymentDetails = paymentDetails; }
}
