package edu.sandiego.comp305;

public class AutoLoan extends Loan {
    public AutoLoan(final double purchasePrice,
                    final double downPaymentAmount,
                    final int years, final Bank bank) {
        super(purchasePrice, downPaymentAmount, years, bank, "AutoLoan");
    }
}
