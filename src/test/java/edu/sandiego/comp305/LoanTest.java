package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class LoanTest {
    private Bank fakeBank;

    @BeforeEach
    void setUp() {
        Bank fakeBank = mock(Bank.class);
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
    void testCalculateMonthlyPaymentZeroPrincipleReturnsZero() {
        final Loan loan = new CarLoan(0.0,0.0,0,fakeBank);
        assertEquals(0.0,loan.calculateMonthlyPayment());
    }

    @Test
    void testCalculateMonthlyPaymentNegativePrincipleReturnsZero() {
        final Loan loan = new CarLoan(0.0,1.0,0,fakeBank);
        assertEquals(0.0,loan.calculateMonthlyPayment());
    }
}

