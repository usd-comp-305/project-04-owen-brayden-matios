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

    public static Bank chooseBank(final Scanner in) {
        System.out.println(
                "Choose bank: 1) Chase Bank 2) Bank Of America "
                        + "3) Wells Fargo");
        switch (readChoice(in, WELLS_FARGO)) {
            case CHASE_BANK:
                return new ChaseBank();
            case BANK_OF_AMERICA:
                return new BankOfAmerica();
            case WELLS_FARGO:
                return new WellsFargoBank();
            default:
                throw new IllegalStateException("Unreachable bank choice");
        }
    }

    private static SimulatorStrategy chooseStrategy(final Scanner in) {
        System.out.println(
                "Enter the number that corresponds with the "
                        + "investment: 1) Invest in a bank account   " +
                        "2) Take out a loan");
        if (readChoice(in, LOAN) == INVEST) {
            return new InvestmentStrategy();
        }
        return new LoanStrategy();
    }

    public static int readChoice(final Scanner in, final int max) {
        while (true) {
            if (in.hasNextInt()) {
                final int choice = in.nextInt();
                if (choice >= 1 && choice <= max) {
                    return choice;
                }
            } else {
                in.next();
            }
            System.out.println(
                    "Invalid choice. Enter a number from 1 to "
                            + max + ".");
        }
    }

    public static double readPositiveDouble(final Scanner in,
                                            final String prompt) {
        while (true) {
            System.out.println(prompt);
            if (in.hasNextDouble()) {
                final double value = in.nextDouble();
                if (value > 0.0) {
                    return value;
                }
            } else {
                in.next();
            }
            System.out.println("Invalid amount. Enter a number above 0.");
        }
    }

    public static int readPositiveInt(final Scanner in,
                                      final String prompt) {
        while (true) {
            System.out.println(prompt);
            if (in.hasNextInt()) {
                final int value = in.nextInt();
                if (value > 0) {
                    return value;
                }
            } else {
                in.next();
            }
            System.out.println(
                    "Invalid number. Enter a whole number above 0.");
        }
    }

    public static void main(final String[] args) {
        try (Scanner in = new Scanner(System.in, StandardCharsets.UTF_8)) {
            System.out.println(
                    "Welcome to the Financial Investment Calculator!");
            boolean again = true;
            while (again) {
                chooseStrategy(in).run(in);
                System.out.println("Run again? (y/n)");
                again = in.next().equalsIgnoreCase("y");
            }
        }
    }
}
