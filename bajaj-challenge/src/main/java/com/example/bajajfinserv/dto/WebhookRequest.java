package com.example.bajajfinserv.dto;

// Represents the body for the initial POST request [cite: 10, 11]
public class WebhookRequest {
    private String name; // [cite: 12]
    private String regNo; // [cite: 13]
    private String email; // [cite: 14]

    // Constructors, Getters, and Setters
    public WebhookRequest(String name, String regNo, String email) {
        this.name = name;
        this.regNo = regNo;
        this.email = email;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}