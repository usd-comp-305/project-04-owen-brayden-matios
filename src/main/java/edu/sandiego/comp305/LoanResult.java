package edu.sandiego.comp305;

public class LoanResult {
    private double monthlyPayment;

    private double totalPaid;

    private double totalInterest;

    public LoanResult(final double monthlyPayment, final double totalPaid,
                      final double totalInterest) {
        this.monthlyPayment = monthlyPayment;
        this.totalPaid = totalPaid;
        this.totalInterest = totalInterest;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    public double getTotalPaid() {
        return totalPaid;
    }

    public double getTotalInterest() {
        return totalInterest;
    }
}
