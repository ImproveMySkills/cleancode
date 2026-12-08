package com.improvemyskills.clean_code.tp1.refactored2.dicounts;

public class PremiumDiscountPolicy implements DiscountPolicy {

    @Override
    public double apply(double amount) {
        return amount * 0.2;
    }
}