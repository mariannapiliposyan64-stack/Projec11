package org.example.models.payment;

public class CreditCardDetails implements PaymentDetails {
    private String creditCardNumber; // JSON: credit_card_number
    private String expirationDate;   // JSON: expiration_date
    private String cvv;              // JSON: cvv
    private String cardHolderName;   // JSON: card_holder_name

    public CreditCardDetails() {
    }

    public CreditCardDetails(String creditCardNumber, String expirationDate, String cvv, String cardHolderName) {
        this.creditCardNumber = creditCardNumber;
        this.expirationDate = expirationDate;
        this.cvv = cvv;
        this.cardHolderName = cardHolderName;
    }

    public String getCreditCardNumber() { return creditCardNumber; }
    public void setCreditCardNumber(String creditCardNumber) { this.creditCardNumber = creditCardNumber; }

    public String getExpirationDate() { return expirationDate; }
    public void setExpirationDate(String expirationDate) { this.expirationDate = expirationDate; }

    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }

    public String getCardHolderName() { return cardHolderName; }
    public void setCardHolderName(String cardHolderName) { this.cardHolderName = cardHolderName; }
}
