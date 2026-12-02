package org.example.models.response.report;

public class TotalSalesPerCountryResponse {
    private String billingCountry; // JSON: billing_country
    private String totalSales;     // JSON: total_sales

    public TotalSalesPerCountryResponse() {
    }

    public String getBillingCountry() { return billingCountry; }
    public void setBillingCountry(String billingCountry) { this.billingCountry = billingCountry; }

    public String getTotalSales() { return totalSales; }
    public void setTotalSales(String totalSales) { this.totalSales = totalSales; }
}
