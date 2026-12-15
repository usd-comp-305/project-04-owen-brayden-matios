# project-04-owen-brayden-matios

> **Note:** For mocking, use `testImplementation 'org.mockito:mockito-core:5.24.0'`

## Financial Investment Calculator
This Java program calculates different types of investments and lets the user compare how their deposits grow depending on their balance, type of account, and bank while keeping track of monthly rates, loans, and mortgages.

---

## Features
* **Supported Banks:** Bank of America, Chase, Wells Fargo
* **Investment Accounts:** `CheckingAccount` and `SavingsAccount`
* **Loan Types:** `AutoLoan` and `Mortgage`
* **Loan Calculations:** Calculates monthly payments, total amount paid, and total interest based on purchase price, down payment, and loan term.
* **Input Validation & Testing:** Unit tests verify handling of invalid menu selections, null bank references, and negative amounts.

---

## SOLID Principles and Design Patterns
* **Strategy Pattern (`SimulatorStrategy`):** Separates user workflows into dedicated classes such as `InvestmentStrategy` and `LoanStrategy`.
* **Template Pattern (`CheckingAccount` and `SavingsAccount`):** Both account types inherit shared behavior from `BankAccount` and implement account-specific details. *(Note: Your original sentence cut off at "...and carries"—update this if needed.)*

---

## Prerequisites
* **Java 21+** (JDK)
* **Gradle** (via the included `./gradlew` wrapper)

---

## Getting Started

1. **Clone the repository:**
   ```bash
   git clone https://github.com/usd-comp-305/project-04-owen-brayden-matios.git
   cd project-04-owen-brayden-matios
   ```

2. **Build the project with Gradle:**
   ```bash
   ./gradlew build
   ```

3. **Run the Simulator:**
   Open `Simulator.java` in IntelliJ IDEA (or VS Code) and click the green **Run** button next to `main`.

4. Pick which type of investment you want (**Bank Account** or **Loan**)

5. Choose which bank you want to do (**Chase Bank**, **Bank of America**, or **Wells Fargo**)

6. Choose which Account Type or Loan Type (**Savings/Checking** or **Auto/Mortgage**)

7. Pick the amount you want to invest in or purchase price (**Your balance** or **payment price**)

8. Decide how long you want to invest in it or how much your down payment will be (**Number of years** or **$ Amount**)

9. View your results (**Final Balance** and **Interest Earned** or **Year** and **Rate**)
