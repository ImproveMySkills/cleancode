package com.improvemyskills.clean_code.tp1.refactored2.dicounts;

import com.improvemyskills.clean_code.tp1.models.Customer;

public class DiscountPolicyFactory {

    public DiscountPolicy getPolicy(Customer customer) {

        return customer.isPremium()
                ? new PremiumDiscountPolicy()
                : new RegularDiscountPolicy();
    }
}
