package com.improvemyskills.clean_code.tp2.adapters;

import com.improvemyskills.clean_code.tp2.domain.model.Payment;
import com.improvemyskills.clean_code.tp2.ports.PaymentGateway;
import org.springframework.stereotype.Component;

@Component
public class StripeAdapter
        implements PaymentGateway {

    @Override
    public boolean processPayment(Payment payment) {

        System.out.println(
                "Stripe payment processed");

        return true;
    }
}