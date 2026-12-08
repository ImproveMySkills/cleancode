package com.improvemyskills.clean_code.tp1.refactored2.notification;

import com.improvemyskills.clean_code.tp1.models.Customer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailNotificationService
        implements NotificationService {

    @Override
    public void sendOrderConfirmation(
            Customer customer,
            double finalAmount) {

        log.info(
                "Sending order confirmation to {} for amount {}",
                customer.getEmail(),
                finalAmount);
    }
}
