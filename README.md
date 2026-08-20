# Bank Management System 🏦

A Java-based Console Application built using **Advanced Java (JDBC)** and **MySQL Database** for managing bank account operations such as account creation, deposits, withdrawals, and balance inquiries.

---

## 📌 Features

- **Create Account**: Register a new user account with name, email, and initial balance.
- **Deposit Funds**: Credit money to an existing account using Account ID.
- **Withdraw Funds**: Debit money from an account with validation for insufficient balance.
- **Check Balance**: Instant balance check by Account ID.
- **Interactive CLI**: Menu-driven command-line user interface.

---

## 🛠️ Tech Stack & Dependencies

- **Language**: Java (JDK 8 or higher)
- **Database**: MySQL 8.x
- **Database Connectivity**: JDBC (Java Database Connectivity)
- **JDBC Driver**: `mysql-connector-j-8.3.0.jar` (Included in `lib/`)
- **IDE**: Eclipse IDE / IntelliJ IDEA / VS Code

---

## 📂 Project Structure

```
Bank_Management_System/
├── src/
│   └── banking/
│       ├── Account.java              # Model class representing Bank Account attributes
│       ├── AccountRepository.java    # Data Access Object (DAO) for MySQL DB operations
│       ├── BankServices.java         # Business logic layer for Deposit, Withdraw & Balance check
│       ├── BankApp_Main.java         # Main entry point containing CLI menu
│       └── DataBase_Connection.java  # JDBC database connection utility
├── lib/
│   └── mysql-connector-j-8.3.0.jar  # MySQL JDBC Driver JAR
├── .classpath                        # Eclipse Classpath configuration
└── .project                          # Eclipse Project configuration
```

---

## 🗄️ Database Setup

Before running the application, make sure MySQL Server is running locally and set up the `bankdb` database.

Execute the following SQL commands in your MySQL client (e.g., MySQL Workbench or Command Line):

```sql
-- Step 1: Create Database
CREATE DATABASE IF NOT EXISTS bankdb;

-- Step 2: Use Database
USE bankdb;

-- Step 3: Create Account Table
CREATE TABLE IF NOT EXISTS account (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    balance DOUBLE NOT NULL
);
```

> **Note:** The default database configuration connects to `jdbc:mysql://localhost:3306/bankdb` with username `root` and password `root`. If your MySQL credentials are different, update them in [AccountRepository.java](file:///e:/ECLIPSE_Programs/Advance%20java/Bank_Management_System/src/banking/AccountRepository.java) and [DataBase_Connection.java](file:///e:/ECLIPSE_Programs/Advance%20java/Bank_Management_System/src/banking/DataBase_Connection.java).

---

## 🚀 How to Run

### Option 1: Using Eclipse IDE (Recommended)
1. Open Eclipse IDE and select **File -> Import -> Existing Projects into Workspace**.
2. Select the project directory `Bank_Management_System`.
3. Ensure `lib/mysql-connector-j-8.3.0.jar` is added to the Java Build Path.
4. Right-click on [BankApp_Main.java](file:///e:/ECLIPSE_Programs/Advance%20java/Bank_Management_System/src/banking/BankApp_Main.java) and select **Run As -> Java Application**.

### Option 2: Using Command Line (Terminal / PowerShell)
1. Navigate to project root directory:
   ```bash
   cd "e:/ECLIPSE_Programs/Advance java/Bank_Management_System"
   ```
2. Compile Java files:
   ```bash
   javac -cp "lib/mysql-connector-j-8.3.0.jar" -d bin src/banking/*.java
   ```
3. Run the application:
   ```bash
   java -cp "bin;lib/mysql-connector-j-8.3.0.jar" banking.BankApp_Main
   ```

---

## 💻 Sample Menu Interface

```text
1.Create Account
2.Deposit
3.Withdraw
4.Check Balance
5.Exit
```

---

## 📜 License

This project is open-source and available under the [MIT License](LICENSE).
