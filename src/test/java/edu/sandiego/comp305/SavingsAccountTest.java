package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class SavingsAccountTest {
    private static final double DELTA = 0.001;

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

    @Test
    void testZeroRateKeepsBalance() {
        when(fakeBank.getRate("SavingsAccount", 1000.0)).thenReturn(0.0);
        final SavingsAccount account =
                new SavingsAccount(1000.0, 10, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        assertEquals(1000.0, result.getFinalBalance(), DELTA);
        assertEquals(0.0, result.getTotalInterest(), DELTA);
    }

}
