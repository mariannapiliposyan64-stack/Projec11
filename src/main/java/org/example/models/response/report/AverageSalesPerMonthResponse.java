package org.example.models.response.report;

public class AverageSalesPerMonthResponse {
    private Integer month;
    private Double average;
    private Double amount;

    public AverageSalesPerMonthResponse() {
    }

    public Integer getMonth() { return month; }
    public void setMonth(Integer month) { this.month = month; }

    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
