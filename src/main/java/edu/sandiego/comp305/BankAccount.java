package edu.sandiego.comp305;

public abstract class BankAccount implements Investment {
    private final double amount;

    private final int years;

    private final Bank bank;

    public BankAccount(final double amount, final int years,
                       final Bank bank) {
        this(validate(amount, years, bank), amount, years, bank);
    }

    private BankAccount(final boolean valid, final double amount,
                        final int years, final Bank bank) {
        this.amount = amount;
        this.years = years;
        this.bank = bank;
    }

    private static boolean validate(final double amount, final int years,
                                    final Bank bank) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Starting Amount has to be positive.");
        }
        if (years < 0) {
            throw new IllegalArgumentException(
                    "Years can never be negative.");
        }
        if (bank == null) {
            throw new IllegalArgumentException(
                    "Bank cannot be null.");
        }
        return true;
    }

    public double getAmount() {
        return amount;
    }

    public int getYears() {
        return years;
    }

    public Bank getBank() {
        return bank;
    }

    @Override
    public abstract InvestmentResult calculateGrowth();
}
