package org.example.models.response;

public class ImageResponse {
    private String id;
    private String byName;     // JSON: by_name
    private String byUrl;      // JSON: by_url
    private String sourceName; // JSON: source_name
    private String sourceUrl;  // JSON: source_url
    private String fileName;   // JSON: file_name
    private String title;

    public ImageResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getByName() { return byName; }
    public void setByName(String byName) { this.byName = byName; }

    public String getByUrl() { return byUrl; }
    public void setByUrl(String byUrl) { this.byUrl = byUrl; }

    public String getSourceName() { return sourceName; }
    public void setSourceName(String sourceName) { this.sourceName = sourceName; }

    public String getSourceUrl() { return sourceUrl; }
    public void setSourceUrl(String sourceUrl) { this.sourceUrl = sourceUrl; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
