package edu.sandiego.comp305;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Simulator {
    public static final int AUTO_LOAN = 1;

    public static final int MORTGAGE = 2;

    private static final int INVEST = 1;

    private static final int LOAN = 2;

    private static final int CHASE_BANK = 1;

    private static final int BANK_OF_AMERICA = 2;

    private static final int WELLS_FARGO = 3;

    private Simulator(){
    }

    public static Bank chooseBank(final Scanner input) {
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

    public static void main(final String[] args) {
        try (Scanner in = new Scanner(System.in, StandardCharsets.UTF_8)) {
            boolean again = true;
            while (again) {
                System.out.println(
                        "Enter the number that corresponds with the "
                                + "investment: 1) Invest   2) Take out a loan");
                final int mode = in.nextInt();
                final SimulatorStrategy strategy;
                if (mode == INVEST) {
                    strategy = new InvestmentStrategy();
                } else if (mode == LOAN) {
                    strategy = new LoanStrategy();
                } else {
                    throw new IllegalArgumentException("Invalid choice");
                }
                strategy.run(in);

                System.out.println("Run again? (y/n)");
                again = in.next().equalsIgnoreCase("y");
            }
        }
    }
}
