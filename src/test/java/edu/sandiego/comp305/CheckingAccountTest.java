package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CheckingAccountTest {
    private static final double DELTA = 0.001;

    private Bank fakeBank;

    @BeforeEach
    void setUp() {
        fakeBank = mock(Bank.class);
    }

    @Test
    void testAccurateGrowthRate() {
        when(fakeBank.getRate("CheckingAccount", 430.0)).thenReturn(0.01);
        final CheckingAccount account =
                new CheckingAccount(430.0, 5, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        assertEquals(451.934, result.getFinalBalance(), DELTA);
        assertEquals(21.934, result.getTotalInterest(), DELTA);
    }

    @Test
    void testZeroRateKeepsBalance() {
        when(fakeBank.getRate("CheckingAccount", 1000.0)).thenReturn(0.0);
        final CheckingAccount account =
                new CheckingAccount(1000.0, 10, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        assertEquals(1000.0, result.getFinalBalance(), DELTA);
        assertEquals(0.0, result.getTotalInterest(), DELTA);
    }

    @Test
    void testBankExceptionPropagates() {
        when(fakeBank.getRate("CheckingAccount", 5.0))
                .thenThrow(new IllegalArgumentException("below minimum"));
        final CheckingAccount account =
                new CheckingAccount(5.0, 5, fakeBank);

        assertThrows(IllegalArgumentException.class,
                () -> account.calculateGrowth());
    }
}
