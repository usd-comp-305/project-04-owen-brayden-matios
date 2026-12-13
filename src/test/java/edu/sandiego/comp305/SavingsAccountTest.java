package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Map;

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

        assertEquals(548.801, result.getFinalBalance(), DELTA);
        assertEquals(118.801, result.getTotalInterest(), DELTA);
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

    @Test
    void testBankExceptionPropagates() {
        when(fakeBank.getRate("SavingsAccount", 5.0))
                .thenThrow(new IllegalArgumentException("below minimum"));
        final SavingsAccount account =
                new SavingsAccount(5.0, 5, fakeBank);

        assertThrows(IllegalArgumentException.class,
                () -> account.calculateGrowth());
    }
}
