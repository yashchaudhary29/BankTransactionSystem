# Bank Transaction System

A console-based Java banking and transaction management application built with **JDBC** and **MySQL**, following a layered `model`, `dao`, and entry-point structure.

## Features

- Create a new customer account and retrieve the generated account number
- Authenticate users with account number and PIN
- Check current account balance
- Add money / deposit funds with transaction logging
- Withdraw funds via MySQL stored procedure (`do_withdraw`)
- Transfer money between accounts using atomic database transactions (`setAutoCommit(false)`, `commit`, `rollback`)
- View mini statement showing the last 5 transactions

## Project Structure

```text
BankTransactionSystem/

├── model/

│   ├── Accounts.java

│   └── Transaction.java

├── dao/

│   ├── DBConnection.java

│   ├── Accountdao.java

│   └── Transactiondao.java

└── Main.java
```

## Prerequisites

- **Java JDK** (JDK 8 or later)
- **MySQL Server** running locally (default port `3306`, database `secure_bank`)
- **MySQL Connector/J** (`.jar` driver)

## Database Setup

Ensure the `secure_bank` database, `accounts` and `transactions` tables, and the `do_withdraw(acc_no, amount)` stored procedure are configured in MySQL before running the application.

Set environment variables for database connection details (optional overrides for defaults `jdbc:mysql://localhost:3306/secure_bank` and `root`):

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/secure_bank"
$env:DB_USER="root"
$env:DB_PASSWORD="your_mysql_password"
```

## Compile and Run (Windows PowerShell)

Compile the source files:

```powershell
javac -cp ".;lib\mysql-connector-j-26.10.0.jar" -d . model\*.java dao\*.java Main.java
```

Run the application:

```powershell
java -cp ".;lib\mysql-connector-j-26.10.0.jar" Main
```
````[cite: 1, 2, 3, 4, 5, 6]
0000

