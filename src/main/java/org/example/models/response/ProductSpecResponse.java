package org.example.models.response;

public class ProductSpecResponse {
    private String id;
    private String productId; // JSON: product_id
    private String specName;  // JSON: spec_name
    private String specValue; // JSON: spec_value
    private String specUnit;  // JSON: spec_unit (nullable)

    public ProductSpecResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getSpecName() { return specName; }
    public void setSpecName(String specName) { this.specName = specName; }

    public String getSpecValue() { return specValue; }
    public void setSpecValue(String specValue) { this.specValue = specValue; }

    public String getSpecUnit() { return specUnit; }
    public void setSpecUnit(String specUnit) { this.specUnit = specUnit; }
}
