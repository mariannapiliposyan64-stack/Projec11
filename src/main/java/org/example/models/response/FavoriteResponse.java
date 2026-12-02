package org.example.models.response;

public class FavoriteResponse {
    private String id;
    private String productId; // JSON: product_id
    private String userId;    // JSON: user_id

    public FavoriteResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}
