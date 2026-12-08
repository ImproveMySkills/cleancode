package com.improvemyskills.clean_code.tp2.domain.model;

public record Seller(
        Long id,
        String name,
        SellerType type) {
}