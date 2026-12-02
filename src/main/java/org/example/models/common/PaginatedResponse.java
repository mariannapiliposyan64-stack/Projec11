package org.example.models.common;

import java.util.List;

public class PaginatedResponse<T> {
    private int currentPage; // JSON: current_page
    private List<T> data;    // JSON: data
    private int from;        // JSON: from
    private int lastPage;    // JSON: last_page
    private int perPage;     // JSON: per_page
    private int to;          // JSON: to
    private int total;       // JSON: total

    public PaginatedResponse() {
    }

    public int getCurrentPage() { return currentPage; }
    public void setCurrentPage(int currentPage) { this.currentPage = currentPage; }

    public List<T> getData() { return data; }
    public void setData(List<T> data) { this.data = data; }

    public int getFrom() { return from; }
    public void setFrom(int from) { this.from = from; }

    public int getLastPage() { return lastPage; }
    public void setLastPage(int lastPage) { this.lastPage = lastPage; }

    public int getPerPage() { return perPage; }
    public void setPerPage(int perPage) { this.perPage = perPage; }

    public int getTo() { return to; }
    public void setTo(int to) { this.to = to; }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }
}
