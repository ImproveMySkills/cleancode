package com.improvemyskills.clean_code.tp2.ports;

import com.improvemyskills.clean_code.tp2.domain.model.Payment;

public interface PaymentGateway {

    boolean processPayment(Payment payment);
}