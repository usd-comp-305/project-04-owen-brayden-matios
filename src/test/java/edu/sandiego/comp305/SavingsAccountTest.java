package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class SavingsAccountTest {

    private Bank fakeBank;

    @BeforeEach
    void setUp() {
        fakeBank = mock(Bank.class);
    }

    @Test
    void testCalculateGrowth() {
        when(fakeBank.getRate("SavingsAccount", 430.0)).thenReturn(0.05);
        final SavingsAccount account =
                new SavingsAccount(430.0, 5, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        final double roundedBalance =
                Math.round(result.getFinalBalance() * 100.0) / 100.0;
        final double roundedInterest =
                Math.round(result.getTotalInterest() * 100.0) / 100.0;

        assertEquals(551.84, roundedBalance);
        assertEquals(121.84, roundedInterest);
    }

    @Test
    void testFirstYearGrowthRate() {
        when(fakeBank.getRate("SavingsAccount", 619.0)).thenReturn(0.05);
        final SavingsAccount account = new SavingsAccount(619.0, 1, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        final double roundedBalance =
                Math.round(result.getFinalBalance() * 100.0) / 100.0;
        final double roundedInterest =
                Math.round(result.getTotalInterest() * 100.0) / 100.0;

        assertEquals(650.67, roundedBalance);
        assertEquals(31.67, roundedInterest);
    }

    @Test
    void testNoInterest() {
        final SavingsAccount account = new SavingsAccount(430.0, 0, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        final double roundedBalance =
                Math.round(result.getFinalBalance() * 100.0) / 100.0;
        final double roundedInterest =
                Math.round(result.getTotalInterest() * 100.0) / 100.0;

        assertEquals(430.0, roundedBalance);
        assertEquals(0.00, roundedInterest);
    }

    @Test
    void testNoBalance() {
        final SavingsAccount account = new SavingsAccount(0.0, 5, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        final double roundedBalance =
                Math.round(result.getFinalBalance() * 100.0) / 100.0;
        final double roundedInterest =
                Math.round(result.getTotalInterest() * 100.0) / 100.0;

        assertEquals(0.00, roundedBalance);
        assertEquals(0.00, roundedInterest);
    }
}
