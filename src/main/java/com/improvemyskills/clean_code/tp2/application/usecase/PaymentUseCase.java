package com.improvemyskills.clean_code.tp2.application.usecase;

import com.improvemyskills.clean_code.tp2.domain.model.Commission;
import com.improvemyskills.clean_code.tp2.domain.model.Payment;
import com.improvemyskills.clean_code.tp2.domain.model.Seller;
import com.improvemyskills.clean_code.tp2.domain.service.CommissionCalculator;
import com.improvemyskills.clean_code.tp2.ports.AuditPort;
import com.improvemyskills.clean_code.tp2.ports.NotificationPort;
import com.improvemyskills.clean_code.tp2.ports.PaymentGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentUseCase {

    private final PaymentGateway paymentGateway;
    private final NotificationPort notificationPort;
    private final AuditPort auditPort;
    private final CommissionCalculator calculator;

    public void execute(
            Payment payment,
            Seller seller) {

        paymentGateway.processPayment(payment);

        Commission commission =
                calculator.calculate(
                        seller,
                        payment.amount());

        notificationPort.send(
                payment.customerEmail(),
                "Payment accepted");

        auditPort.log(
                "Commission : "
                        + commission.amount());
    }
}
