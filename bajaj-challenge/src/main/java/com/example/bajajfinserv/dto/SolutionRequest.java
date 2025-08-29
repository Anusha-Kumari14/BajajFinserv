package com.example.bajajfinserv.dto;

// Represents the body for the final solution submission [cite: 29, 30]
public class SolutionRequest {
    private String finalQuery; // [cite: 31]

    // Constructor, Getter, and Setter
    public SolutionRequest(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    public String getFinalQuery() { return finalQuery; }
    public void setFinalQuery(String finalQuery) { this.finalQuery = finalQuery; }
}