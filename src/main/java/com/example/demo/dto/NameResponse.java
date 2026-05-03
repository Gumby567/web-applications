package com.example.demo.dto;

public class NameResponse {
    private String fullName;

    public NameResponse(String fullName) {
        this.fullName = fullName;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}
