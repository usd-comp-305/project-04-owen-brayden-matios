package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class LoanTest {
    private Bank fakeBank;

    @BeforeEach
    void setUp() {
        fakeBank = mock(Bank.class);
    }

    @Test
    void testCalculateResultIsNull() {
        final Loan loan = new CarLoan(0.0,0.0,0,null);
        assertNull(loan.calculateResult());
    }

    @Test
    void testCalculateMonthlyPaymentIsZero() {
        final Loan loan = new HouseLoan(0.0,0.0,0,null);
        assertEquals(0.0, loan.calculateMonthlyPayment());
    }

    @Test
    void testCalculateMonthlyPaymentZeroPrincipalReturnsZero() {
        final Loan loan = new CarLoan(0.0,0.0,0,fakeBank);
        assertEquals(0.0,loan.calculateMonthlyPayment());
    }

    @Test
    void testCalculateMonthlyPaymentNegativePrincipleReturnsZero() {
        final Loan loan = new CarLoan(0.0,1.0,0,fakeBank);
        assertEquals(0.0,loan.calculateMonthlyPayment());
    }

    @Test
    void testCalculateMonthlyPaymentZeroRateSplitsPrincipal() {
        when(fakeBank.getRate("Auto")).thenReturn(0.0);
        final Loan loan = new CarLoan(1200.0,0.0,1,fakeBank);
        assertEquals(100.0,loan.calculateMonthlyPayment());
    }
}

