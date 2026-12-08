package com.improvemyskills.clean_code.tp2.domain.strategy;

import com.improvemyskills.clean_code.tp2.domain.model.Commission;

public class StandardCommissionStrategy
        implements CommissionStrategy {

    @Override
    public Commission calculate(double amount) {
        return new Commission(amount * 0.10);
    }
}