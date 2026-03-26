#!/bin/bash

# ─────────────────────────────────────────
#   ATM System - Project Structure Setup
# ─────────────────────────────────────────

PROJECT="ATM-System"

echo "🏧 Creating ATM-System project structure..."

# Create directories
mkdir -p "$PROJECT/src"
mkdir -p "$PROJECT/data"

# Create Java source files
touch "$PROJECT/src/User.java"
touch "$PROJECT/src/Transaction.java"
touch "$PROJECT/src/FileUtil.java"
touch "$PROJECT/src/ATMService.java"
touch "$PROJECT/src/LoginGUI.java"
touch "$PROJECT/src/RegisterGUI.java"
touch "$PROJECT/src/MenuGUI.java"

# Create data files
touch "$PROJECT/data/users.txt"
touch "$PROJECT/data/transactions.txt"

# Create README
cat > "$PROJECT/README.md" << 'EOF'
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
│   ├── RegisterGUI.java   # Registration screen (Swing GUI)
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
EOF

echo ""
echo "✅ Done! Project structure created:"
echo ""
find "$PROJECT" | sed 's|[^/]*/|  |g'
echo ""
echo "📂 Navigate into your project:"
echo "   cd $PROJECT"
