package edu.sandiego.comp305;

public class CheckingAccount extends BankAccount {
    private static final String ACCOUNT_TYPE = "CheckingAccount";

    private static final double BASE_MULTIPLIER = 1.0;

    public CheckingAccount(final double amount, final int years,
                           final Bank bank) {
        super(amount, years, bank);
    }

    @Override
    public InvestmentResult calculateGrowth() {
        final double rate = getBank().getRate(ACCOUNT_TYPE, getAmount());
        final double finalBalance =
                getAmount() * Math.pow(BASE_MULTIPLIER + rate, getYears());
        final double totalInterest = finalBalance - getAmount();
        return new InvestmentResult(finalBalance, totalInterest);
    }
}
