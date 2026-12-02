package org.example.models.response.report;

public class CustomersByCountryResponse {
    private Integer amount;
    private String country;

    public CustomersByCountryResponse() {
    }

    public Integer getAmount() { return amount; }
    public void setAmount(Integer amount) { this.amount = amount; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
