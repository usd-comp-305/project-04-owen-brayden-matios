package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LoanTest {
    private static final double DECIMAL_DEVIATION = 0.01;

    private Bank fakeBank;

    @BeforeEach
    void setUp() {
        fakeBank = mock(Bank.class);
    }

    @Test
    void testCalculateResultIsZero() {
        final Loan loan = new AutoLoan(0.0, 0.0, 0, fakeBank);
        final LoanResult result = loan.calculateResult();
        assertEquals(0.0, result.getMonthlyPayment());
        assertEquals(0.0, result.getTotalPaid());
        assertEquals(0.0, result.getTotalInterest());
    }

    @Test
    void testCalculateResultMonthlyCarPaymentOfOneDollar() {
        when(fakeBank.getRate("AutoLoan", 1)).thenReturn(0.0);
        final Loan loan = new AutoLoan(12.0, 0.0, 1, fakeBank);
        final LoanResult result = loan.calculateResult();
        assertEquals(1.0, result.getMonthlyPayment(), DECIMAL_DEVIATION);
        assertEquals(12.0, result.getTotalPaid(), DECIMAL_DEVIATION);
        assertEquals(0.0, result.getTotalInterest(), DECIMAL_DEVIATION);
    }

    @Test
    void testCalculateResultThirtyYearMortgage() {
        when(fakeBank.getRate("Mortgage", 30)).thenReturn(0.06);
        final Loan loan = new Mortgage(200000.0, 0.0, 30, fakeBank);
        final LoanResult result = loan.calculateResult();
        assertEquals(1199.10, result.getMonthlyPayment(), DECIMAL_DEVIATION);
        assertEquals(431676.38, result.getTotalPaid(), 0.1);
        assertEquals(231676.38, result.getTotalInterest(), 0.1);
    }

    @Test
    void testCalculateMonthlyPaymentIsZero() {
        final Loan loan = new Mortgage(0.0,0.0,0,null);
        assertEquals(0.0, loan.calculateMonthlyPayment());
    }

    @Test
    void testCalculateMonthlyPaymentZeroPrincipalReturnsZero() {
        final Loan loan = new AutoLoan(0.0,0.0,0,fakeBank);
        assertEquals(0.0,loan.calculateMonthlyPayment());
    }

    @Test
    void testCalculateMonthlyPaymentNegativePrincipleReturnsZero() {
        final Loan loan = new AutoLoan(0.0,1.0,0,fakeBank);
        assertEquals(0.0,loan.calculateMonthlyPayment());
    }

    @Test
    void testCalculateMonthlyPaymentZeroRateSplitsPrincipal() {
        when(fakeBank.getRate("AutoLoan", 1)).thenReturn(0.0);
        final Loan loan = new AutoLoan(1200.0,0.0,1,fakeBank);
        assertEquals(100.0,loan.calculateMonthlyPayment());
    }

    @Test
    void testCalculateMonthlyPaymentThirtyYearMortgageAtSixPercent() {
        when(fakeBank.getRate("Mortgage", 30)).thenReturn(0.06);
        final Loan loan = new Mortgage(200000.0, 0.0, 30, fakeBank);
        assertEquals(1199.10, loan.calculateMonthlyPayment(),
                DECIMAL_DEVIATION);
    }

    @Test
    void testCalculateMonthlyPaymentSameInputsGiveSamePaymentForCarAndHouse() {
        when(fakeBank.getRate("AutoLoan", 5)).thenReturn(0.06);
        when(fakeBank.getRate("Mortgage", 5)).thenReturn(0.06);
        final Loan car = new AutoLoan(20000.0, 0.0, 5, fakeBank);
        final Loan house = new Mortgage(20000.0, 0.0, 5, fakeBank);
        assertEquals(car.calculateMonthlyPayment(),
                house.calculateMonthlyPayment(), DECIMAL_DEVIATION);
    }

    @Test
    void testCalculateGrowthMatchesCalculateResult() {
        when(fakeBank.getRate("AutoLoan", 5)).thenReturn(0.06);
        final Loan loan = new AutoLoan(30000.0, 10000.0, 5, fakeBank);

        final LoanResult loanResult = loan.calculateResult();
        final InvestmentResult growth = loan.calculateGrowth();

        assertEquals(loanResult.getTotalPaid(),
                growth.getFinalBalance(), DECIMAL_DEVIATION);
        assertEquals(loanResult.getTotalInterest(),
                growth.getTotalInterest(), DECIMAL_DEVIATION);
    }
}
