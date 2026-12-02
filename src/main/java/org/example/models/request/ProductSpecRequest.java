package org.example.models.request;

public class ProductSpecRequest {
    private String productId; // JSON: product_id (required in schema)
    private String specName;  // JSON: spec_name (required)
    private String specValue; // JSON: spec_value (required)
    private String specUnit;  // JSON: spec_unit (nullable)

    public ProductSpecRequest() {
    }

    public ProductSpecRequest(String productId, String specName, String specValue, String specUnit) {
        this.productId = productId;
        this.specName = specName;
        this.specValue = specValue;
        this.specUnit = specUnit;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getSpecName() { return specName; }
    public void setSpecName(String specName) { this.specName = specName; }

    public String getSpecValue() { return specValue; }
    public void setSpecValue(String specValue) { this.specValue = specValue; }

    public String getSpecUnit() { return specUnit; }
    public void setSpecUnit(String specUnit) { this.specUnit = specUnit; }
}
