package org.example.models.response.report;

public class TotalSalesOfYearsResponse {
    private Integer year;
    private Double total;

    public TotalSalesOfYearsResponse() {
    }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
}
