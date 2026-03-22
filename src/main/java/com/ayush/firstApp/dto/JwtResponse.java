package com.ayush.firstApp.dto;

public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private String email;

    public JwtResponse(String token, String email) {
        this.token = token;
        this.email = email;
    }

    public String getToken() { return token; }
    public String getType() { return type; }
    public String getEmail() { return email; }
}
