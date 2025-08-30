====================================
ATM PROJECT DOCUMENTATION
====================================

📂 Project Structure
--------------------
ATM-Project/
│── .vscode/                → VS Code settings (auto-generated)
│── bin/                    → Compiled .class files
│   └── atm/
│       ├── ATM.class
│       ├── Account.class
│       ├── OptionsMenu.class
│── src/                    → Java source code
│   └── atm/
│       ├── ATM.java        → Main class (entry point)
│       ├── Account.java    → Handles account details & transactions
│       ├── OptionsMenu.java→ Provides login & menu handling
│── Documentation.txt       → Project documentation

--------------------
⚙️ Compilation Steps
--------------------
1. Navigate to source folder:
   cd src

2. Compile all files into bin directory:
   javac -d ../bin atm/*.java

3. Run the program from bin:
   java -cp ../bin atm.ATM

--------------------
📌 File Descriptions
--------------------
1. ATM.java
   - Main class with `public static void main(String[] args)`
   - Starts the application
   - Calls `OptionsMenu.getLogin()`

2. Account.java
   - Stores customer number & PIN
   - Handles checking/saving account balances
   - Provides deposit, withdraw, and balance methods

3. OptionsMenu.java
   - Provides login functionality
   - Validates customer credentials
   - Displays menu for transactions (check balance, deposit, withdraw)

--------------------
🛠 Future Enhancements
--------------------
- Add file/database storage for accounts
- Support multiple users
- Add transaction history
- Improve UI (Swing/JavaFX or Web interface)

====================================
