package com.improvemyskills.clean_code.tp1.refactored2.notification;

import com.improvemyskills.clean_code.tp1.models.Customer;

public interface NotificationService {

    void sendOrderConfirmation(
            Customer customer,
            double finalAmount);
}
