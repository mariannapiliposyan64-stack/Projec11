package org.example.models.response.report;

public class TopSellingCategoriesResponse {
    private String categoryName; // JSON: category_name
    private String totalEarned;  // JSON: total_earned

    public TopSellingCategoriesResponse() {
    }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getTotalEarned() { return totalEarned; }
    public void setTotalEarned(String totalEarned) { this.totalEarned = totalEarned; }
}
