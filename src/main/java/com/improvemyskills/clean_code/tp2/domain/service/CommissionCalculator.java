package com.improvemyskills.clean_code.tp2.domain.service;

import com.improvemyskills.clean_code.tp2.domain.factory.CommissionStrategyFactory;
import com.improvemyskills.clean_code.tp2.domain.model.Commission;
import com.improvemyskills.clean_code.tp2.domain.model.Seller;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CommissionCalculator {

    private final CommissionStrategyFactory factory;

    public Commission calculate(
            Seller seller,
            double amount) {

        return factory
                .getStrategy(seller.type())
                .calculate(amount);
    }
}