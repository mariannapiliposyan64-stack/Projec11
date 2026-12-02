package org.example.models.payment;

public class BankTransferDetails implements PaymentDetails {
    private String bankName;      // JSON: bank_name
    private String accountName;   // JSON: account_name
    private String accountNumber; // JSON: account_number

    public BankTransferDetails() {
    }

    public BankTransferDetails(String bankName, String accountName, String accountNumber) {
        this.bankName = bankName;
        this.accountName = accountName;
        this.accountNumber = accountNumber;
    }

    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }

    public String getAccountName() { return accountName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
}
