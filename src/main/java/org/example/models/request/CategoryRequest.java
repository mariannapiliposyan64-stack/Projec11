package org.example.models.request;

public class CategoryRequest {
    private String name;
    private String slug;
    private String parentId; // JSON: parent_id (nullable)

    public CategoryRequest() {
    }

    public CategoryRequest(String name, String slug, String parentId) {
        this.name = name;
        this.slug = slug;
        this.parentId = parentId;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }

    public String getParentId() { return parentId; }
    public void setParentId(String parentId) { this.parentId = parentId; }
}
