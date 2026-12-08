package com.improvemyskills.clean_code.tp1.refactored;

import com.improvemyskills.clean_code.tp1.models.Customer;
import com.improvemyskills.clean_code.tp1.models.Order;

import java.util.Objects;

public class OrderManager {

    private static final double PREMIUM_DISCOUNT = 0.20;
    private static final double REGULAR_DISCOUNT = 0.05;

    public void processOrder(Order order) {

        validate(order);

        double discountRate = getDiscountRate(order.getCustomer());
        double finalAmount = calculateFinalAmount(order.getAmount(), discountRate);

        logOrder(order, discountRate, finalAmount);

        sendEmail(
                order.getCustomer().getEmail(),
                buildMessage(finalAmount));
    }

    private void validate(Order order) {

        Objects.requireNonNull(order, "Order cannot be null");

        if (order.getAmount() <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        Objects.requireNonNull(
                order.getCustomer(),
                "Customer cannot be null");
    }

    private double getDiscountRate(Customer customer) {

        return customer.isPremium()
                ? PREMIUM_DISCOUNT
                : REGULAR_DISCOUNT;
    }

    private double calculateFinalAmount(
            double amount,
            double discountRate) {

        return amount - (amount * discountRate);
    }

    private void logOrder(
            Order order,
            double discountRate,
            double finalAmount) {

        System.out.printf(
                "Customer=%s Discount=%.2f FinalAmount=%.2f%n",
                //order.getCustomer().getEmail(),
                discountRate,
                finalAmount);
    }

    private String buildMessage(double amount) {
        return "Your order amount is " + amount;
    }

    private void sendEmail(String email, String message) {
        System.out.println("Sending email to " + email);
    }
}