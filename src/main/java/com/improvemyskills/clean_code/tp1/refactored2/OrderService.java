package com.improvemyskills.clean_code.tp1.refactored2;

import com.improvemyskills.clean_code.tp1.models.Order;
import com.improvemyskills.clean_code.tp1.refactored2.dicounts.DiscountPolicy;
import com.improvemyskills.clean_code.tp1.refactored2.dicounts.DiscountPolicyFactory;
import com.improvemyskills.clean_code.tp1.refactored2.notification.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final DiscountPolicyFactory factory;
    private final NotificationService notificationService;

    public void process(Order order) {

        validate(order);

        DiscountPolicy policy =
                factory.getPolicy(order.getCustomer());

        double finalAmount =
                policy.apply(order.getAmount());

        notificationService.sendOrderConfirmation(
                order.getCustomer(),
                finalAmount);
    }

    private void validate(Order order) {
        Objects.requireNonNull(order);
        Objects.requireNonNull(order.getCustomer());

        if (order.getAmount() <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
    }
}