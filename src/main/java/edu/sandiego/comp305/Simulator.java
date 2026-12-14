package edu.sandiego.comp305;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.Map;

public class Simulator {
    private static final int INVEST = 1;

    private static final int LOAN = 2;

    private static final int CHASE_BANK = 1;

    private static final int BANK_OF_AMERICA = 2;

    private static final int WELLS_FARGO = 3;

    private static final int AUTO_LOAN = 1;

    private static final int MORTGAGE = 2;

    private static final double PERCENT = 100.0;

    private Simulator(){
    }

    private static Bank chooseBank(final Scanner input) {
        System.out.println(
                "Choose bank: 1) Chase Bank 2) Bank Of America 3) Wells Fargo");
        final int choice = input.nextInt();
        switch (choice) {
            case CHASE_BANK:
                return new ChaseBank();
            case BANK_OF_AMERICA:
                return new BankOfAmerica();
            case WELLS_FARGO:
                return new WellsFargoBank();
            default:
                throw new IllegalArgumentException();
        }
    }

    private static void runAccount(final Scanner in) {
        final Bank bank = chooseBank(in);
        System.out.println("Amount to invest:");
        final double amount = in.nextDouble();
        System.out.println("Years:");
        final int years = in.nextInt();

        final Investment account = new SavingsAccount(amount, years, bank);
        final InvestmentResult result = account.calculateGrowth();
        System.out.printf("Final balance: $%.2f%n", result.getFinalBalance());
        System.out.printf("Interest earned: $%.2f%n",
                result.getTotalInterest());
    }

    private static void runLoan(final Scanner in) {
        final Bank bank = chooseBank(in);
        System.out.println("Loan: 1) Auto  2) Mortgage");
        final int type = in.nextInt();
        final String loanKey;
        if (type == AUTO_LOAN) {
            loanKey = "AutoLoan";
        } else if (type == MORTGAGE) {
            loanKey = "Mortgage";
        } else {
            throw new IllegalArgumentException("Invalid loan choice");
        }
        System.out.println("Purchase price:");
        final double price = in.nextDouble();
        System.out.println("Down payment:");
        final double down = in.nextDouble();
        printTerms(bank, loanKey);
        System.out.println("Years:");
        final int years = in.nextInt();

        final Loan loan;
        if (type == AUTO_LOAN) {
            loan = new AutoLoan(price, down, years, bank);
        } else {
            loan = new Mortgage(price, down, years, bank);
        }
        final LoanResult result = loan.calculateResult();
        System.out.printf("Monthly payment: $%.2f%n",
                result.getMonthlyPayment());
        System.out.printf("Total paid: $%.2f%n", result.getTotalPaid());
        System.out.printf("Total interest: $%.2f%n",
                result.getTotalInterest());
    }

    private static void printTerms(final Bank bank, final String loanKey) {
        System.out.println("Available terms:");
        System.out.println("+-------+---------+");
        System.out.println("| Years |  Rate   |");
        System.out.println("+-------+---------+");
        for (Map.Entry<Integer, Double> entry
                : bank.getLoanRates(loanKey).entrySet()) {
            System.out.printf("| %5d | %6.3f%% |%n",
                    entry.getKey(), entry.getValue() * PERCENT);
        }
        System.out.println("+-------+---------+");
    }

    public static void main(final String[] args) {
        try (Scanner in = new Scanner(System.in, StandardCharsets.UTF_8)) {
            System.out.println(
                    "Enter the number that corresponds with the investment:" +
                            " 1) Invest   2) Take out a loan");
            final int mode = in.nextInt();
            if (mode == INVEST) {
                runAccount(in);
            } else if (mode == LOAN) {
                runLoan(in);
            } else {
                throw new IllegalArgumentException("Invalid choice");
            }
        }
    }
}
