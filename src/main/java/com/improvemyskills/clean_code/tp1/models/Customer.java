package com.improvemyskills.clean_code.tp1.models;

public class Customer {

    private String email;
    private boolean premium;

    public Customer(String email, boolean premium) {
        this.email = email;
        this.premium = premium;
    }

    public String getEmail() {
        return email;
    }

    public boolean isPremium() {
        return premium;
    }
}

/**
 public record Customer(
 String email,
 boolean premium) {
 }
 */