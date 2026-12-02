package org.example.models.payment;

public class GiftCardDetails implements PaymentDetails {
    private String giftCardNumber; // JSON: gift_card_number
    private String validationCode; // JSON: validation_code

    public GiftCardDetails() {
    }

    public GiftCardDetails(String giftCardNumber, String validationCode) {
        this.giftCardNumber = giftCardNumber;
        this.validationCode = validationCode;
    }

    public String getGiftCardNumber() { return giftCardNumber; }
    public void setGiftCardNumber(String giftCardNumber) { this.giftCardNumber = giftCardNumber; }

    public String getValidationCode() { return validationCode; }
    public void setValidationCode(String validationCode) { this.validationCode = validationCode; }
}
