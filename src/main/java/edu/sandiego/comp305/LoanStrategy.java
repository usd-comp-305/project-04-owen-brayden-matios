package edu.sandiego.comp305;

import java.util.Scanner;

public class LoanStrategy implements SimulatorStrategy{
    public void run(final Scanner in) {
        final Bank bank = Simulator.chooseBank(in);
        System.out.println("Loan: 1) Car  2) House");
        final int type = in.nextInt();
        System.out.println("Purchase price:");
        final double price = in.nextDouble();
        System.out.println("Down payment:");
        final double down = in.nextDouble();
        System.out.println("Years:");
        final int years = in.nextInt();

        final Loan loan;
        if (type == Simulator.AUTO_LOAN) {
            loan = new AutoLoan(price, down, years, bank);
        } else if (type == Simulator.MORTGAGE) {
            loan = new Mortgage(price, down, years, bank);
        } else {
            throw new IllegalArgumentException("Invalid loan choice");
        }
        final LoanResult result = loan.calculateResult();
        System.out.printf("Monthly payment: $%.2f%n",
                result.getMonthlyPayment());
        System.out.printf("Total paid: $%.2f%n", result.getTotalPaid());
        System.out.printf("Total interest: $%.2f%n",
                result.getTotalInterest());
    }
}
