package edu.sandiego.comp305;

public abstract class Loan implements Investment {
    protected static final int MONTHS_PER_YEAR = 12;

    protected double purchasePrice;

    protected double downPaymentPrice;

    protected int years;

    protected Bank bank;

    protected String loanType;

    public Loan (final double purchasePrice, final double downPaymentPrice,
                 final int years, final Bank bank, final String loanType) {
        this.purchasePrice = purchasePrice;
        this.downPaymentPrice = downPaymentPrice;
        this.years = years;
        this.bank = bank;
        this.loanType = loanType;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public double getDownPaymentPrice() {
        return downPaymentPrice;
    }

    public int getYears() {
        return years;
    }

    public Bank getBank() {
        return bank;
    }

    public String getLoanType() {
        return loanType;
    }

    public LoanResult calculateResult(){
        final double monthlyPayment = calculateMonthlyPayment();
        if (monthlyPayment <= 0.0){
            return new LoanResult(0.0, 0.0, 0.0);
        }

        final double principal = purchasePrice - downPaymentPrice;
        final double totalPaid = monthlyPayment * years * MONTHS_PER_YEAR;
        final double totalInterest = totalPaid - principal;
        return new LoanResult(monthlyPayment, totalPaid, totalInterest);
    }

    public double calculateMonthlyPayment(){
        final double principal = purchasePrice - downPaymentPrice;
        final int months = years * MONTHS_PER_YEAR;
        if (principal <= 0.0 || months <= 0) {
            return 0.0;
        }

        final double monthlyRate =
                bank.getRate(loanType, years) / MONTHS_PER_YEAR;
        if (monthlyRate == 0) {
            return principal / months;
        }

        return principal * monthlyRate
                / (1 - Math.pow(1 + monthlyRate, -months));
    }

    @Override
    public InvestmentResult calculateGrowth() {
        final LoanResult result = calculateResult();
        return new InvestmentResult(result.getTotalPaid(),
                result.getTotalInterest());
    }
}

