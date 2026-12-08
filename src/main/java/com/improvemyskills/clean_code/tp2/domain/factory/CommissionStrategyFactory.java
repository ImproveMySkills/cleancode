package com.improvemyskills.clean_code.tp2.domain.factory;

import com.improvemyskills.clean_code.tp2.domain.model.SellerType;
import com.improvemyskills.clean_code.tp2.domain.strategy.CommissionStrategy;
import com.improvemyskills.clean_code.tp2.domain.strategy.PartnerCommissionStrategy;
import com.improvemyskills.clean_code.tp2.domain.strategy.PremiumCommissionStrategy;
import com.improvemyskills.clean_code.tp2.domain.strategy.StandardCommissionStrategy;
import org.springframework.stereotype.Component;

@Component
public class CommissionStrategyFactory {

    public CommissionStrategy getStrategy(
            SellerType sellerType) {

        return switch (sellerType) {

            case STANDARD ->
                    new StandardCommissionStrategy();

            case PREMIUM ->
                    new PremiumCommissionStrategy();

            case PARTNER ->
                    new PartnerCommissionStrategy();
        };
    }
}