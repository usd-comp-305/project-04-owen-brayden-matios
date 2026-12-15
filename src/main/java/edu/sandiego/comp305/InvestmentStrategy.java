package edu.sandiego.comp305;

import java.util.Scanner;

public class InvestmentStrategy implements SimulatorStrategy{
    public void run(final Scanner in) {
        final Bank bank = Simulator.chooseBank(in);
        System.out.println("Amount to invest:");
        final double amount = in.nextDouble();
        System.out.println("Years:");
        final int years = in.nextInt();

        final Investment account = new SavingsAccount(amount, years, bank);
        final InvestmentResult result = account.calculateGrowth();
        System.out.printf("Final balance: $%.2f%n",
                result.getFinalBalance());
        System.out.printf("Interest earned: $%.2f%n",
                result.getTotalInterest());
    }
}
