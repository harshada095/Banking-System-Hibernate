package com.bank.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.bank.config.HibernateUtil;
import com.bank.model.Account;
import com.bank.model.Customer;

public class CustomerDao {

    // Login using Account Number & PIN
    public Customer login(int accountNo, int pin) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Customer customer = session.createQuery(
                "from Customer where accountNo = :acc and pin = :pin",
                Customer.class)
                .setParameter("acc", accountNo)
                .setParameter("pin", pin)
                .uniqueResult();

        session.close();
        return customer;
    }

    public void deposit(Customer c, double amount) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction txHibernate = session.beginTransaction();

        Account acc = session.createQuery(
                "from Account where customer.id = :id",
                Account.class)
                .setParameter("id", c.getId())
                .uniqueResult();

        acc.setBalance(acc.getBalance() + amount);

        com.bank.model.Transaction t =
                new com.bank.model.Transaction("Deposit", amount, acc);

        session.save(t);
        session.update(acc);

        txHibernate.commit();
        session.close();

        System.out.println("✅ Deposited " + amount + " successfully!");
    }

    public void withdraw(Customer c, double amount) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction txHibernate = session.beginTransaction();

        Account acc = session.createQuery(
                "from Account where customer.id = :id",
                Account.class)
                .setParameter("id", c.getId())
                .uniqueResult();

        if (acc.getBalance() >= amount) {
            acc.setBalance(acc.getBalance() - amount);

            com.bank.model.Transaction t =
                    new com.bank.model.Transaction("Withdraw", amount, acc);

            session.save(t);
            session.update(acc);

            System.out.println("✅ Withdrawn " + amount + " successfully!");
        } else {
            System.out.println("❌ Insufficient balance!");
        }

        txHibernate.commit();
        session.close();
    }

    public void checkBalance(Customer c) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Account acc = session.createQuery(
                "from Account where customer.id = :id",
                Account.class)
                .setParameter("id", c.getId())
                .uniqueResult();

        System.out.println("💰 Current Balance: " + acc.getBalance());
        session.close();
    }

    public void viewTransactions(Customer c) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<com.bank.model.Transaction> transactions = session.createQuery(
                "from Transaction where account.customer.id = :id",
                com.bank.model.Transaction.class)
                .setParameter("id", c.getId())
                .list();

        System.out.println("\n📜 Transaction History:");
        for (com.bank.model.Transaction t : transactions) {
            System.out.println(
                    t.getDate() + " | " +
                    t.getType() + " | Amount: " +
                    t.getAmount()
            );
        }
        session.close();
    }
}
