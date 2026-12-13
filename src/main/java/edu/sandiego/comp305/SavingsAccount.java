package edu.sandiego.comp305;

public class SavingsAccount extends BankAccount {
    private static final String ACCOUNT_TYPE = "savings";

    private static final double BASE_MULTIPLIER = 1.0;

    private static final int MONTHS = 12;

    public SavingsAccount(final double amount, final int years,
                          final Bank bank) {
        super(amount, years, bank);
    }

    @Override
    public InvestmentResult calculateGrowth() {
        final double annualRate = getBank().getRate(ACCOUNT_TYPE);
        final double monthlyRate = annualRate / MONTHS;
        final int totalMonths = getYears() * MONTHS;
        final double finalBalance = getAmount() *
                Math.pow(BASE_MULTIPLIER + monthlyRate, totalMonths);
        final double totalInterest = finalBalance - getAmount();
        return new InvestmentResult(finalBalance, totalInterest);
    }
}
