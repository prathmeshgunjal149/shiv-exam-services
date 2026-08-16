package com.shivexam.shivexamservices.dto;

public class LoginResponse {

    private String message;
    private String role;
    private Long id;
    private String name;

    public LoginResponse() {
    }

    public LoginResponse(String message, String role, Long id, String name) {
        this.message = message;
        this.role = role;
        this.id = id;
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}