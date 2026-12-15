# project-04-owen-brayden-matios
# For mocking, use testImplementation 'org.mockito:mockito-core:5.24.0'

Financial Investment Calculator

This Java program calculates different types of investments and lets the user 
compare how their deposits grow depending on their balance, type of account, and bank
while keeping track of monthly rate as well as loans and mortgages


Features

Types of Banks: Bank of America, Chase, WellsFargo
Investment Accounts: CheckingAccount and SavingsAccount
Types of Loans: AutoLoan and Mortgage

Calculates monthly payments, total amount paid, and total interest based on purchase price, down payment, and loan term.
Test cases check for invalid menu selections, null bank references, and negative amounts.

SOLID Principles and Design Patterns:

Strategy Pattern (SimulatorStrategy): Sets user workflows into multiple classes such as InvestmentStrategy and Loan Strategy.
Template Pattern (Checking and Savings Account): Both types of accounts take from BankAccount's interface and carries


Project Structure

Pre-code requirements

• Java 21+ (JDK)
• Gradle (via the included ./gradlew wrapper)

Getting Started


1. Clone the repository

bash
git clone https://github.com/usd-comp-305/project-04-owen-brayden-matios.git
cd project-04-owen-brayden-matios

2. Make sure Gradle builds properly

./gradlew build

3. Run simulator class
