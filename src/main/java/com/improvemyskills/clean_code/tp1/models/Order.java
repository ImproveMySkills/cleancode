package com.improvemyskills.clean_code.tp1.models;

public class Order {

    private Customer customer;
    private double amount;

    public Order(Customer customer, double amount) {
        this.customer = customer;
        this.amount = amount;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getAmount() {
        return amount;
    }
}



/**
public record Order(
        Customer customer,
        double amount) {
}

 */