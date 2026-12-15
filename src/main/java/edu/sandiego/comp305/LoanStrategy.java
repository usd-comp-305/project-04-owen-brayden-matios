package edu.sandiego.comp305;

import java.util.Map;
import java.util.Scanner;

public class LoanStrategy implements SimulatorStrategy {

    private static final double PERCENT = 100.0;

    public void run(final Scanner in) {
        final Bank bank = Simulator.chooseBank(in);
        System.out.println("Loan: 1) Auto  2) Mortgage");
        final int type = in.nextInt();
        final String loanKey;
        if (type == Simulator.AUTO_LOAN) {
            loanKey = "AutoLoan";
        } else if (type == Simulator.MORTGAGE) {
            loanKey = "Mortgage";
        } else {
            throw new IllegalArgumentException("Invalid loan choice");
        }
        final double price =
                Simulator.readPositiveDouble(in, "Purchase price:");
        System.out.println("Down payment:");
        final double down = in.nextDouble();
        printTerms(bank, loanKey);
        final int years = askTerm(in, bank, loanKey);
        final Loan loan;
        if (type == Simulator.AUTO_LOAN) {
            loan = new AutoLoan(price, down, years, bank);
        } else {
            loan = new Mortgage(price, down, years, bank);
        }
        final LoanResult result = loan.calculateResult();
        System.out.printf("Monthly payment: $%.2f%n",
                result.getMonthlyPayment());
        System.out.printf("Total paid: $%.2f%n",
                result.getTotalPaid());
        System.out.printf("Total interest: $%.2f%n",
                result.getTotalInterest());
    }

    private void printTerms(final Bank bank, final String loanKey) {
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

    private int askTerm(final Scanner in, final Bank bank,
                        final String loanKey) {
        final Map<Integer, Double> valid = bank.getLoanRates(loanKey);
        while (true) {
            System.out.println("Years:");
            if (in.hasNextInt()) {
                final int years = in.nextInt();
                if (valid.containsKey(years)) {
                    return years;
                }
            } else {
                in.next();
            }
            System.out.println(
                    "Invalid term. Choose a term from the table.");
        }
    }
}
