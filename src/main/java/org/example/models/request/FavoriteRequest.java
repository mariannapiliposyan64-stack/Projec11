package org.example.models.request;

public class FavoriteRequest {
    private String productId; // JSON: product_id

    public FavoriteRequest() {
    }

    public FavoriteRequest(String productId) {
        this.productId = productId;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
}
