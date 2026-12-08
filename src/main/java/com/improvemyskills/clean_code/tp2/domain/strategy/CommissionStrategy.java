package com.improvemyskills.clean_code.tp2.domain.strategy;

import com.improvemyskills.clean_code.tp2.domain.model.Commission;

public interface CommissionStrategy {

    Commission calculate(double amount);
}