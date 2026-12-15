package edu.sandiego.comp305;

import java.util.Scanner;

public class InvestmentStrategy implements SimulatorStrategy {
    private static final int SAVINGS = 1;

    private static final int CHECKING = 2;

    @Override
    public void run(final Scanner in) {
        final Bank bank = Simulator.chooseBank(in);
        System.out.println("Account type: 1) Savings  2) Checking");
        final int type = in.nextInt();
        if (type != SAVINGS && type != CHECKING) {
            throw new IllegalArgumentException("Invalid account choice");
        }
        System.out.println("Amount to invest:");
        final double amount = in.nextDouble();
        System.out.println("Years:");
        final int years = in.nextInt();

        final Investment account;
        if (type == SAVINGS) {
            account = new SavingsAccount(amount, years, bank);
        } else {
            account = new CheckingAccount(amount, years, bank);
        }
        final InvestmentResult result = account.calculateGrowth();
        System.out.printf("Final balance: $%.2f%n",
                result.getFinalBalance());
        System.out.printf("Interest earned: $%.2f%n",
                result.getTotalInterest());
    }
}
