🏦 Bank Management System (Java)

A simple Bank Management System implemented in Java using Object-Oriented Programming (OOP) concepts such as inheritance, polymorphism, method overriding, and encapsulation.

This project demonstrates how different types of bank accounts operate and how basic banking operations are handled.

📌 Features

Create different types of bank accounts

Savings Account

Current Account

Deposit money

Withdraw money

Add interest to savings account

Overdraft facility for current account

Transfer funds between accounts

Check account balance

🧠 OOP Concepts Used

Inheritance

SavingsAccount and CurrentAccount extend Account

Method Overriding

Custom withdraw() logic for CurrentAccount

Encapsulation

Private fields with public getters

Polymorphism

Accounts handled using Account reference in Bank

🗂️ Project Structure
├── Account.java
├── SavingsAccount.java
├── CurrentAccount.java
├── Bank.java
└── Main.java

🚀 How to Run the Project
1️⃣ Clone the repository
git clone https://github.com/your-username/bank-management-system.git
cd bank-management-system

2️⃣ Compile the project
javac Account.java Bank.java CurrentAccount.java SavingsAccount.java Main.java

3️⃣ Run the program
java Main

🧪 Sample Output
Account added successfully
1000.0 deposited. New balance is: 401000.0
Interest added: 10025.0
Transferred 5000.0 from SA123 to AF456

🛠️ Technologies Used

Java (JDK 8 or above)

VS Code

Git & GitHub

📚 Future Improvements

Menu-driven console interface

Exception handling

File handling for data persistence

User authentication

Database integration

👨‍💻 Author

shamkumar.V

GitHub: https://github.com/shamkumarv

⭐ Acknowledgement

This project is created for learning and practicing Java OOP concepts.
