package com.bank.model;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(name = "account_no", unique = true, nullable = false)
    private int accountNo;

    @Column(nullable = false)
    private int pin;

    // Default constructor (required by Hibernate)
    public Customer() {
    }

    // Parameterized constructor
    public Customer(String name, int accountNo, int pin) {
        this.name = name;
        this.accountNo = accountNo;
        this.pin = pin;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }
}
