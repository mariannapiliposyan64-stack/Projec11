package org.example.models.response.report;

public class AverageSalesPerWeekResponse {
    private Integer week;
    private Double average;
    private Double amount;

    public AverageSalesPerWeekResponse() {
    }

    public Integer getWeek() { return week; }
    public void setWeek(Integer week) { this.week = week; }

    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
