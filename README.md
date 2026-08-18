# 🏦 Banking System

A console-based banking application built using **Java, JDBC, MySQL, and Maven**.

The application connects to a MySQL database and provides basic banking operations including checking account balance, crediting money, debiting money, and transferring funds between accounts.

---

## 📌 Project Overview

The Banking System is a Java-based console application designed to demonstrate how a Java application can interact with a relational database using **JDBC (Java Database Connectivity)**.

The application performs banking operations directly on a MySQL database using parameterized SQL queries and JDBC transaction management.

---

## ✨ Features

- 💰 Check account balance
- 💵 Credit money into an account
- 💸 Debit money from an account
- 🔄 Transfer money between accounts
- 🗄️ MySQL database integration
- 🔌 JDBC-based database connectivity
- 🔐 Parameterized SQL queries using `PreparedStatement`
- 🔄 Database transaction management using `commit()` and `rollback()`
- 🔑 Database password managed through an environment variable
- 📦 Maven-based project management

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| JDBC | Java-MySQL connectivity |
| MySQL | Database |
| Maven | Dependency and project management |
| IntelliJ IDEA | Development |
| Git | Version control |
| GitHub | Source code hosting |

---

## 🏗️ Application Architecture

```text
                    ┌─────────────────────┐
                    │        User         │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │   Console Interface │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │  Banking Operations │
                    ├─────────────────────┤
                    │  Check Balance      │
                    │  Credit Money       │
                    │  Debit Money        │
                    │  Transfer Money     │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │        JDBC         │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │    MySQL Database   │
                    │      bank_db        │
                    └─────────────────────┘
                    

## 🗄️ Database Design

### Database

```text
bank_db
```

### Table

```text
account
```

### Schema

| Column | Data Type | Constraint |
|---|---|---|
| `account_no` | `INT` | Primary Key, NOT NULL |
| `account_holder_name` | `VARCHAR(20)` | Nullable |
| `balance` | `DECIMAL(10,2)` | Nullable |

### Database Structure

```text
bank_db
│
└── account
    │
    ├── account_no
    ├── account_holder_name
    └── balance
```

Each account is uniquely identified by `account_no`.

---

## 💻 Available Operations

When the application starts, the user can select one of the following operations:

```text
1 → Check Balance
2 → Debit Money
3 → Credit Money
4 → Transfer Money
```

### 1. Check Balance

The user provides an account number.

The application retrieves the corresponding account from MySQL and displays the available balance.

### 2. Credit Money

The specified amount is added to the account balance.

### 3. Debit Money

The specified amount is deducted from the account balance.

### 4. Transfer Money

Money is transferred from one account to another.

The transfer uses a database transaction:

```text
Start Transaction
       │
       ▼
Debit Sender
       │
       ▼
Credit Receiver
       │
       ▼
Both Operations Successful?
      / \
    Yes  No
     │    │
     ▼    ▼
  COMMIT ROLLBACK
```

This allows the debit and credit operations to be handled as a single database transaction.

---

## 🔌 JDBC Implementation

The application uses JDBC to communicate with MySQL.

The main JDBC components used include:

- `Connection`
- `PreparedStatement`
- `ResultSet`
- `DriverManager`

Parameterized SQL queries are used instead of directly concatenating user input into SQL statements.

Example:

```java
String sql = "SELECT * FROM account WHERE account_no = ?";

PreparedStatement preparedStatement =
        connection.prepareStatement(sql);

preparedStatement.setInt(1, accountNumber);
```

---

## 🔄 Transaction Management

The application uses JDBC transaction management for operations that modify account balances.

Transactions are controlled using:

```java
connection.setAutoCommit(false);
connection.commit();
connection.rollback();
```

For example, a money transfer follows the concept:

```text
Debit Sender
     +
Credit Receiver
     ↓
   COMMIT
```

If the transaction fails:

```text
Transaction Failure
        ↓
     ROLLBACK
```

---

## 🔐 Database Configuration

Database credentials should not be stored directly in the source code.

The application reads the MySQL password using the environment variable:

```text
DB_PASSWORD
```

Example:

```text
DB_PASSWORD=<your-mysql-password>
```

The application uses the following local database configuration:

```text
Database: bank_db
Username: root
```

> ⚠️ Never commit database passwords, API keys, or other sensitive credentials to GitHub.

---

## 🚀 Getting Started

### Prerequisites

Make sure you have the following installed:

- Java JDK
- Maven
- MySQL Server
- IntelliJ IDEA or another Java IDE

---

### 1. Clone the Repository

```bash
git clone https://github.com/udit-tech25/Banking_System.git
cd Banking_System
```

---

### 2. Create the Database

Open MySQL and run:

```sql
CREATE DATABASE bank_db;
```

---

### 3. Create the Account Table

```sql
USE bank_db;

CREATE TABLE account (
    account_no INT PRIMARY KEY,
    account_holder_name VARCHAR(20),
    balance DECIMAL(10,2)
);
```

---

### 4. Add Sample Data

You can add your own test accounts.

Example:

```sql
INSERT INTO account
(account_no, account_holder_name, balance)
VALUES
(1001, 'Demo User 1', 25000.00),
(1002, 'Demo User 2', 13000.50);
```

---

### 5. Configure Database Password

Configure the environment variable:

```text
DB_PASSWORD=<your-mysql-password>
```

Do not put your actual password in this README.

---

### 6. Run the Application

Open the project in IntelliJ IDEA and run:

```text
Main.java
```

---

## 📁 Project Structure

```text
Banking_System/
│
├── .gitignore
├── pom.xml
├── README.md
│
└── src/
    └── main/
        └── java/
            └── org/
                └── example/
                    └── Main.java
```

---

## 📚 Concepts Demonstrated

This project demonstrates practical implementation of:

- Object-Oriented Programming
- Java classes and objects
- Constructors
- Exception handling
- JDBC
- MySQL
- SQL
- `PreparedStatement`
- `ResultSet`
- Database transactions
- `commit()`
- `rollback()`
- Maven
- Environment variables
- Git
- GitHub

---

## 🔮 Future Improvements

The project can be extended with:

- User authentication
- Account creation
- Transaction history
- Improved input validation
- Better exception handling
- Separate DAO and service layers
- Account model/entity classes
- Transaction logging
- Unit testing
- Integration testing
- Improved console interface
- More comprehensive database design
- REST API using Spring Boot

---

## 👨‍💻 Author

**Udit**

BTech Computer Science & Engineering

---

## 📄 License

This project is intended for educational and learning purposes.