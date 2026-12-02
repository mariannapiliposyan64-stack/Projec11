package org.example.models.response;

import java.util.List;

public class CategoryTreeResponse {
    private String id;
    private String parentId; // JSON: parent_id (nullable)
    private String name;
    private String slug;
    private List<CategoryResponse> subCategories; // JSON: sub_categories

    public CategoryTreeResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getParentId() { return parentId; }
    public void setParentId(String parentId) { this.parentId = parentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }

    public List<CategoryResponse> getSubCategories() { return subCategories; }
    public void setSubCategories(List<CategoryResponse> subCategories) { this.subCategories = subCategories; }
}
