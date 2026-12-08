package com.improvemyskills.clean_code.tp2.domain.model;

public record Payment(
        Long id,
        double amount,
        String customerEmail) {
}