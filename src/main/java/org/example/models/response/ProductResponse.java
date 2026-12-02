package org.example.models.response;

public class ProductResponse {
    private String id;
    private String name;
    private String description;
    private Double price;
    private Boolean isLocationOffer; // JSON: is_location_offer
    private Boolean isRental;        // JSON: is_rental
    private Boolean inStock;         // JSON: in_stock
    private String co2Rating;        // JSON: co2_rating
    private Boolean isEcoFriendly;   // JSON: is_eco_friendly
    private BrandResponse brand;
    private CategoryResponse category;
    private ImageResponse productImage; // JSON: product_image

    public ProductResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Boolean getIsLocationOffer() { return isLocationOffer; }
    public void setIsLocationOffer(Boolean isLocationOffer) { this.isLocationOffer = isLocationOffer; }

    public Boolean getIsRental() { return isRental; }
    public void setIsRental(Boolean isRental) { this.isRental = isRental; }

    public Boolean getInStock() { return inStock; }
    public void setInStock(Boolean inStock) { this.inStock = inStock; }

    public String getCo2Rating() { return co2Rating; }
    public void setCo2Rating(String co2Rating) { this.co2Rating = co2Rating; }

    public Boolean getIsEcoFriendly() { return isEcoFriendly; }
    public void setIsEcoFriendly(Boolean isEcoFriendly) { this.isEcoFriendly = isEcoFriendly; }

    public BrandResponse getBrand() { return brand; }
    public void setBrand(BrandResponse brand) { this.brand = brand; }

    public CategoryResponse getCategory() { return category; }
    public void setCategory(CategoryResponse category) { this.category = category; }

    public ImageResponse getProductImage() { return productImage; }
    public void setProductImage(ImageResponse productImage) { this.productImage = productImage; }
}
