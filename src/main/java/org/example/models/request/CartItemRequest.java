package org.example.models.request;

public class CartItemRequest {
    private String productId; // JSON: product_id (required)
    private Integer quantity; // JSON: quantity (required)

    public CartItemRequest() {
    }

    public CartItemRequest(String productId, Integer quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
