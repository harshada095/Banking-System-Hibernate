# 🏦 Banking System using Java & Hibernate

A console-based Banking System application developed using **Java**, **Hibernate ORM**, and **MySQL**.  
This project demonstrates core banking operations such as customer management, deposits, withdrawals, and transaction tracking.

---

## 📌 Features

### 👨‍💼 Admin
- Add new customer
- Remove customer
- View all customers

### 👤 Customer
- Login using **Account Number & PIN**
- Deposit money
- Withdraw money
- Check balance
- View transaction history

---

## 🛠️ Technologies Used

- Java (JDK 8+)
- Hibernate (ORM)
- MySQL
- Maven
- JDBC
- Git & GitHub

---

## 🗂️ Project Structure

src/
└── com/bank/
├── main/ # Main menu & application start
├── dao/ # Data Access Objects
├── model/ # Entity classes
└── config/ # Hibernate configuration


---

## 🗃️ Database Design

### Tables
- customers
- accounts
- transactions

### Relationships
- One Customer → One Account
- One Account → Many Transactions

---

## 🔐 Login Details

### Admin
- Password: `admin123`

### Customer
- Login using **Account Number**
- Authentication using **PIN**

---

## ⚙️ How to Run the Project

1. Clone the repository:
   ```bash
   git clone https://github.com/YOUR_USERNAME/Banking-System-Hibernate.git
2.Import project into:

Eclipse / IntelliJ (as Maven Project)

3.Configure MySQL:

Update hibernate.cfg.xml with DB username & password

4.Run:

MainMenu.java
