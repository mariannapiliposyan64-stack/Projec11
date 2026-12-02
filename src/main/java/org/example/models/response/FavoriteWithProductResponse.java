package org.example.models.response;

public class FavoriteWithProductResponse extends FavoriteResponse {
    private ProductResponse product;

    public FavoriteWithProductResponse() {
    }

    public ProductResponse getProduct() { return product; }
    public void setProduct(ProductResponse product) { this.product = product; }
}
