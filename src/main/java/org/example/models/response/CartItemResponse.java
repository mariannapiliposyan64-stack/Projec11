package org.example.models.response;

public class CartItemResponse {
    private String id;
    private Integer quantity;
    private Double discountPercentage; // JSON: discount_percentage
    private String cartId;             // JSON: cart_id
    private String productId;          // JSON: product_id
    private ProductResponse product;

    public CartItemResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getDiscountPercentage() { return discountPercentage; }
    public void setDiscountPercentage(Double discountPercentage) { this.discountPercentage = discountPercentage; }

    public String getCartId() { return cartId; }
    public void setCartId(String cartId) { this.cartId = cartId; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public ProductResponse getProduct() { return product; }
    public void setProduct(ProductResponse product) { this.product = product; }
}
