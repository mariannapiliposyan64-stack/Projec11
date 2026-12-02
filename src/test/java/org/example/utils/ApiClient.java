package org.example.utils;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.StringJoiner;

public class ApiClient {
    public static final String BASE_URL = "https://api.practicesoftwaretesting.com";

    private final HttpClient httpClient;

    public ApiClient() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .build();
    }

    public HttpResponse<String> get(String path) {
        return get(path, null, null);
    }

    public HttpResponse<String> get(String path, String bearerToken) {
        return get(path, bearerToken, null);
    }

    public HttpResponse<String> get(String path, String bearerToken, Map<String, String> queryParams) {
        String url = buildUrl(path, queryParams);
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .header("Accept", "application/json")
                .GET();
        if (bearerToken != null && !bearerToken.isBlank()) {
            builder.header("Authorization", "Bearer " + bearerToken);
        }
        return send(builder.build());
    }

    public HttpResponse<String> getSse(String path, String bearerToken, Map<String, String> queryParams, String lastEventId) {
        String url = buildUrl(path, queryParams);
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .header("Accept", "text/event-stream")
                .GET();
        if (bearerToken != null && !bearerToken.isBlank()) {
            builder.header("Authorization", "Bearer " + bearerToken);
        }
        if (lastEventId != null && !lastEventId.isBlank()) {
            builder.header("Last-Event-ID", lastEventId);
        }
        return send(builder.build());
    }

    public HttpResponse<String> post(String path, Object body) {
        return post(path, body, null);
    }

    public HttpResponse<String> post(String path, Object body, String bearerToken) {
        return sendWithBody("POST", path, body, bearerToken);
    }

    public HttpResponse<String> put(String path, Object body, String bearerToken) {
        return sendWithBody("PUT", path, body, bearerToken);
    }

    public HttpResponse<String> patch(String path, Object body, String bearerToken) {
        return sendWithBody("PATCH", path, body, bearerToken);
    }

    public HttpResponse<String> delete(String path, String bearerToken) {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .timeout(Duration.ofSeconds(20))
                .header("Accept", "application/json")
                .DELETE();
        if (bearerToken != null && !bearerToken.isBlank()) {
            builder.header("Authorization", "Bearer " + bearerToken);
        }
        return send(builder.build());
    }

    private HttpResponse<String> sendWithBody(String method, String path, Object body, String bearerToken) {
        String jsonBody = body == null ? "" : (body instanceof String ? (String) body : JsonUtils.toJson(body));
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .timeout(Duration.ofSeconds(20))
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .method(method, HttpRequest.BodyPublishers.ofString(jsonBody));
        if (bearerToken != null && !bearerToken.isBlank()) {
            builder.header("Authorization", "Bearer " + bearerToken);
        }
        return send(builder.build());
    }

    private HttpResponse<String> send(HttpRequest request) {
        try {
            return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new RuntimeException("HTTP call failed: " + request.method() + " " + request.uri(), e);
        }
    }

    private String buildUrl(String path, Map<String, String> queryParams) {
        if (queryParams == null || queryParams.isEmpty()) {
            return BASE_URL + path;
        }
        StringJoiner joiner = new StringJoiner("&", "?", "");
        for (Map.Entry<String, String> entry : queryParams.entrySet()) {
            joiner.add(URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8) + "="
                    + URLEncoder.encode(entry.getValue(), StandardCharsets.UTF_8));
        }
        return BASE_URL + path + joiner;
    }
}
