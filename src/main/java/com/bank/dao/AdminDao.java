package com.bank.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.bank.config.HibernateUtil;
import com.bank.model.Customer;
import com.bank.model.Account;

public class AdminDao {

    // Add customer using Account Number & PIN
    public void addCustomer(String name, int accountNo, int pin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Create Customer
        Customer c = new Customer(name, accountNo, pin);
        session.save(c);

        // Create Account with initial balance 0
        Account acc = new Account(c, 0.0);
        session.save(acc);

        tx.commit();
        session.close();

        System.out.println("✅ Customer added successfully!");
        System.out.println("➡ Account Number: " + accountNo);
    }

    public void removeCustomer(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Customer c = session.get(Customer.class, id);
        if (c != null) {
            session.delete(c);
            System.out.println("✅ Customer deleted successfully.");
        } else {
            System.out.println("❌ Customer not found!");
        }

        tx.commit();
        session.close();
    }

    public void viewAllCustomers() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Customer> customers =
                session.createQuery("from Customer", Customer.class).list();

        System.out.println("\n--- Customer List ---");
        for (Customer c : customers) {
            System.out.println(
                "ID: " + c.getId() +
                " | Name: " + c.getName() +
                " | Account No: " + c.getAccountNo()
            );
        }
        session.close();
    }
}
