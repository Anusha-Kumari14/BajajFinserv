package com.example.bajajfinserv.dto;

// Represents the response from the webhook generation [cite: 16]
public class WebhookResponse {
    private String webhookURL; // [cite: 17]
    private String accessToken; // [cite: 18]

    // Getters and Setters
    public String getWebhookURL() { return webhookURL; }
    public void setWebhookURL(String webhookURL) { this.webhookURL = webhookURL; }
    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
}