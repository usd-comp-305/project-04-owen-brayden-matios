package edu.sandiego.comp305;

public class Mortgage extends Loan {
    public Mortgage(final double purchasePrice,
                    final double downPaymentAmount,
                    final int years, final Bank bank) {
        super(purchasePrice, downPaymentAmount, years, bank, "Mortgage");
    }
}
