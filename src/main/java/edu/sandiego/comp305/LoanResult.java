package edu.sandiego.comp305;

public class LoanResult {
    private final double monthlyPayment;

    private final double totalPaid;

    private final double totalInterest;

    public LoanResult(double monthlyPayment, double totalPaid,
                      double totalInterest) {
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
