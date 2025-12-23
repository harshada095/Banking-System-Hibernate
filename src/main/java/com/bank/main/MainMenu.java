package com.bank.main;

import java.util.Scanner;
import com.bank.dao.*;
import com.bank.model.Customer;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdminDao adminDao = new AdminDao();
        CustomerDao customerDao = new CustomerDao();

        while (true) {
            System.out.println("\n==== Banking System ====");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter admin password: ");
                    String adminPass = sc.next();
                    if (adminPass.equals("admin123")) {
                        adminMenu(adminDao, sc);
                    } else {
                        System.out.println("❌ Invalid password!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    System.out.print("Enter PIN: ");
                    int pin = sc.nextInt();

                    Customer c = customerDao.login(accNo, pin);
                    if (c != null) {
                        customerMenu(customerDao, sc, c);
                    } else {
                        System.out.println("❌ Invalid Account Number or PIN!");
                    }
                    break;

                case 3:
                    System.out.println("👋 Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void adminMenu(AdminDao dao, Scanner sc) {
        sc.nextLine(); // clear buffer
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Remove Customer");
            System.out.println("3. View All Customers");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();
                    System.out.print("PIN: ");
                    int pin = sc.nextInt();
                    dao.addCustomer(name, accNo, pin);
                    break;

                case 2:
                    System.out.print("Enter Customer ID to remove: ");
                    int id = sc.nextInt();
                    dao.removeCustomer(id);
                    break;

                case 3:
                    dao.viewAllCustomers();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void customerMenu(CustomerDao dao, Scanner sc, Customer c) {
        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. View Transactions");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    dao.deposit(c, dep);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double amt = sc.nextDouble();
                    dao.withdraw(c, amt);
                    break;

                case 3:
                    dao.checkBalance(c);
                    break;

                case 4:
                    dao.viewTransactions(c);
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
