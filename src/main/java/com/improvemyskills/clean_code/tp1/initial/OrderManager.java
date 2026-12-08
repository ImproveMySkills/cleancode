package com.improvemyskills.clean_code.tp1.initial;

import com.improvemyskills.clean_code.tp1.models.Order;

public class OrderManager {

    public void processOrder(Order order) {

        if (order != null) {

            if (order.getAmount() > 0) {

                if (order.getCustomer() != null) {

                    if (order.getCustomer().isPremium()) {

                        double discount = order.getAmount() * 0.2;
                        double finalAmount = order.getAmount() - discount;

                        System.out.println("Customer is premium");
                        System.out.println("Discount applied: " + discount);
                        System.out.println("Final amount: " + finalAmount);

                        sendEmail(order.getCustomer().getEmail(),
                                "Your order amount is " + finalAmount);

                    } else {

                        double discount = order.getAmount() * 0.05;
                        double finalAmount = order.getAmount() - discount;

                        System.out.println("Customer is regular");
                        System.out.println("Discount applied: " + discount);
                        System.out.println("Final amount: " + finalAmount);

                        sendEmail(order.getCustomer().getEmail(),
                                "Your order amount is " + finalAmount);
                    }

                } else {
                    System.out.println("Customer is missing");
                }

            } else {
                System.out.println("Invalid amount");
            }

        } else {
            System.out.println("Order is null");
        }
    }

    private void sendEmail(String email, String message) {
        System.out.println("Sending email to " + email);
    }
}