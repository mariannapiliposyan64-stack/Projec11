package org.example.models.request;

public class ProductRequest {
    private String name;
    private String description;
    private Double price;
    private String categoryId;      // JSON: category_id
    private String brandId;         // JSON: brand_id
    private String productImageId;  // JSON: product_image_id
    private Boolean isLocationOffer; // JSON: is_location_offer
    private Boolean isRental;       // JSON: is_rental
    private String co2Rating;       // JSON: co2_rating

    public ProductRequest() {
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getCategoryId() { return categoryId; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }

    public String getBrandId() { return brandId; }
    public void setBrandId(String brandId) { this.brandId = brandId; }

    public String getProductImageId() { return productImageId; }
    public void setProductImageId(String productImageId) { this.productImageId = productImageId; }

    public Boolean getIsLocationOffer() { return isLocationOffer; }
    public void setIsLocationOffer(Boolean isLocationOffer) { this.isLocationOffer = isLocationOffer; }

    public Boolean getIsRental() { return isRental; }
    public void setIsRental(Boolean isRental) { this.isRental = isRental; }

    public String getCo2Rating() { return co2Rating; }
    public void setCo2Rating(String co2Rating) { this.co2Rating = co2Rating; }
}
