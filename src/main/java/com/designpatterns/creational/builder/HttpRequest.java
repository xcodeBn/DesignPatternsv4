package com.designpatterns.creational.builder;

import java.util.HashMap;
import java.util.Map;

/**
 * HttpRequest class with many optional parameters.
 * Perfect candidate for Builder pattern!
 *
 * Without Builder, you'd need:
 * - Telescoping constructors (nightmare to maintain)
 * - Many setters (mutable object, not thread-safe)
 *
 * @author Hassan Bazzoun
 */
public class HttpRequest {

    // Required parameters
    private final String url;
    private final String method;

    // Optional parameters
    private final Map<String, String> headers;
    private final Map<String, String> queryParams;
    private final String body;
    private final int timeout;
    private final boolean followRedirects;
    private final String userAgent;
    private final String contentType;

    /**
     * Private constructor - can only be called by Builder
     */
    private HttpRequest(Builder builder) {
        // Required
        this.url = builder.url;
        this.method = builder.method;

        // Optional
        this.headers = builder.headers;
        this.queryParams = builder.queryParams;
        this.body = builder.body;
        this.timeout = builder.timeout;
        this.followRedirects = builder.followRedirects;
        this.userAgent = builder.userAgent;
        this.contentType = builder.contentType;
    }

    /**
     * Execute the HTTP request (simulated)
     */
    public String execute() {
        StringBuilder request = new StringBuilder();
        request.append("\n").append("=".repeat(60)).append("\n");
        request.append("Executing HTTP Request:\n");
        request.append("-".repeat(60)).append("\n");
        request.append(method).append(" ").append(buildFullUrl()).append("\n");
        request.append("-".repeat(60)).append("\n");

        // Headers
        if (!headers.isEmpty()) {
            request.append("Headers:\n");
            headers.forEach((key, value) ->
                request.append("  ").append(key).append(": ").append(value).append("\n")
            );
        }

        // Content Type
        if (contentType != null) {
            request.append("  Content-Type: ").append(contentType).append("\n");
        }

        // User Agent
        if (userAgent != null) {
            request.append("  User-Agent: ").append(userAgent).append("\n");
        }

        request.append("-".repeat(60)).append("\n");

        // Body
        if (body != null && !body.isEmpty()) {
            request.append("Request Body:\n");
            request.append(body).append("\n");
            request.append("-".repeat(60)).append("\n");
        }

        // Configuration
        request.append("Configuration:\n");
        request.append("  Timeout: ").append(timeout).append("ms\n");
        request.append("  Follow Redirects: ").append(followRedirects).append("\n");
        request.append("=".repeat(60)).append("\n");

        String result = request.toString();
        System.out.println(result);
        return result;
    }

    /**
     * Build full URL with query parameters
     */
    private String buildFullUrl() {
        if (queryParams.isEmpty()) {
            return url;
        }

        StringBuilder fullUrl = new StringBuilder(url);
        fullUrl.append("?");

        queryParams.forEach((key, value) ->
            fullUrl.append(key).append("=").append(value).append("&")
        );

        // Remove trailing &
        return fullUrl.substring(0, fullUrl.length() - 1);
    }

    /**
     * Builder class - this is where the magic happens!
     */
    public static class Builder {
        // Required parameters
        private final String url;
        private final String method;

        // Optional parameters - initialized to default values
        private Map<String, String> headers = new HashMap<>();
        private Map<String, String> queryParams = new HashMap<>();
        private String body = "";
        private int timeout = 30000; // 30 seconds default
        private boolean followRedirects = true;
        private String userAgent = "Java-HttpClient/1.0";
        private String contentType = null;

        /**
         * Builder constructor with required parameters
         * This ensures URL and method are always provided
         */
        public Builder(String url, String method) {
            this.url = url;
            this.method = method;
        }

        /**
         * Add a header
         * Returns 'this' to enable method chaining
         */
        public Builder addHeader(String key, String value) {
            this.headers.put(key, value);
            return this; // Return this for method chaining!
        }

        /**
         * Add multiple headers
         */
        public Builder addHeaders(Map<String, String> headers) {
            this.headers.putAll(headers);
            return this;
        }

        /**
         * Add a query parameter
         */
        public Builder addQueryParam(String key, String value) {
            this.queryParams.put(key, value);
            return this;
        }

        /**
         * Add multiple query parameters
         */
        public Builder addQueryParams(Map<String, String> params) {
            this.queryParams.putAll(params);
            return this;
        }

        /**
         * Set request body
         */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /**
         * Set timeout in milliseconds
         */
        public Builder timeout(int timeout) {
            this.timeout = timeout;
            return this;
        }

        /**
         * Set whether to follow redirects
         */
        public Builder followRedirects(boolean follow) {
            this.followRedirects = follow;
            return this;
        }

        /**
         * Set user agent
         */
        public Builder userAgent(String userAgent) {
            this.userAgent = userAgent;
            return this;
        }

        /**
         * Set content type
         */
        public Builder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        /**
         * Build the HttpRequest object
         * This is the final step
         */
        public HttpRequest build() {
            // Could add validation here
            if (url == null || url.isEmpty()) {
                throw new IllegalStateException("URL cannot be null or empty");
            }
            return new HttpRequest(this);
        }
    }

    // Getters (no setters - object is immutable!)
    public String getUrl() { return url; }
    public String getMethod() { return method; }
    public Map<String, String> getHeaders() { return new HashMap<>(headers); }
    public String getBody() { return body; }
    public int getTimeout() { return timeout; }
}
