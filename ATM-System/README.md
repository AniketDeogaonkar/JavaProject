# 🏧 ATM System

A Java-based ATM simulation with GUI support.

## 📁 Project Structure

```
ATM-System/
│
├── src/
│   ├── User.java          # User model (account info)
│   ├── Transaction.java   # Transaction model
│   ├── FileUtil.java      # File read/write utility
│   ├── ATMService.java    # Core ATM business logic
│   ├── LoginGUI.java      # Login screen (Swing GUI)
│   └── MenuGUI.java       # Main menu screen (Swing GUI)
│
├── data/
│   ├── users.txt          # Stored user credentials & balance
│   └── transactions.txt   # Transaction history log
│
└── README.md
```

## 🚀 How to Run

```bash
javac src/*.java
java -cp src LoginGUI
```

## 👥 Team Members
- 

## 📌 Features
- [ ] User Login / Authentication
- [ ] Check Balance
- [ ] Deposit & Withdraw
- [ ] Transaction History
- [ ] File-based Data Persistence
