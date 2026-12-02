package org.example.models.payment;

public class BuyNowPayLaterDetails implements PaymentDetails {
    private String monthlyInstallments; // JSON: monthly_installments

    public BuyNowPayLaterDetails() {
    }

    public BuyNowPayLaterDetails(String monthlyInstallments) {
        this.monthlyInstallments = monthlyInstallments;
    }

    public String getMonthlyInstallments() { return monthlyInstallments; }
    public void setMonthlyInstallments(String monthlyInstallments) { this.monthlyInstallments = monthlyInstallments; }
}
