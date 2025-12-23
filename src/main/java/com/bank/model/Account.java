package com.bank.model;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double balance;

    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    public Account() {}

    public Account(Customer customer, double balance) {
        this.customer = customer;
        this.balance = balance;
    }

    // Getters & Setters
    public int getId() { return id; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}
