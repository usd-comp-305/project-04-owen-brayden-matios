package edu.sandiego.comp305;

import java.util.Scanner;

public class Simulator {
    private static final int CHASE_BANK = 1;

    private static final int BANK_OF_AMERICA = 2;

    private static final int WELLS_FARGO = 3;

    private static Bank chooseBank(final Scanner input) {
        System.out.println("Choose bank: 1) Chase Bank 2) Bank Of America 3) Wells Fargo);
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
    
    public void run(){
    }

    public static void main(final String[] args) {
    }
}
