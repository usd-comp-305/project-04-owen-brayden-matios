package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MortgageTest {
    private Bank fakeBank;

    @BeforeEach
    void setUp() {
        fakeBank = mock(Bank.class);
    }

    @Test
    void testCalculateResultUsesMortgageRate() {
        when(fakeBank.getRate("Mortgage", 5)).thenReturn(0.06);
        final Loan loan = new AutoLoan(30000.0, 10000.0, 5, fakeBank);
        assertEquals(386.66,
                loan.calculateResult().getMonthlyPayment(), 0.01);
    }

    @Test
    void calculateMonthlyPayment() {
        final Loan loan = new Mortgage(0.0,0.0,0,null);
        assertEquals(0.0, loan.calculateMonthlyPayment());
    }
}
