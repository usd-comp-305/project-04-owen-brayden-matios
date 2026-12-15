package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CheckingAccountTest {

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

        final double roundedBalance =
                Math.round(result.getFinalBalance() * 100.0) / 100.0;
        final double roundedInterest =
                Math.round(result.getTotalInterest() * 100.0) / 100.0;

        assertEquals(451.93, roundedBalance);
        assertEquals(21.93, roundedInterest);
    }

    @Test
    void testFirstYearGrowthRate() {
        when(fakeBank.getRate("CheckingAccount", 619.0)).thenReturn(0.01);
        final CheckingAccount account = new CheckingAccount(619.0, 1, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        final double roundedBalance =
                Math.round(result.getFinalBalance() * 100.0) / 100.0;
        final double roundedInterest =
                Math.round(result.getTotalInterest() * 100.0) / 100.0;

        assertEquals(625.19, roundedBalance);
        assertEquals(6.19, roundedInterest);
    }

    @Test
    void testNoInterest() {
        final CheckingAccount account = new CheckingAccount(430.0, 0, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        final double roundedBalance =
                Math.round(result.getFinalBalance() * 100.0) / 100.0;
        final double roundedInterest =
                Math.round(result.getTotalInterest() * 100.0) / 100.0;

        assertEquals(430.0, roundedBalance);
        assertEquals(0.0, roundedInterest);
    }

    @Test
    void testNoBalance() {
        final CheckingAccount account = new CheckingAccount(0.0, 5, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        final double roundedBalance =
                Math.round(result.getFinalBalance() * 100.0) / 100.0;
        final double roundedInterest =
                Math.round(result.getTotalInterest() * 100.0) / 100.0;

        assertEquals(0.0, roundedBalance);
        assertEquals(0.0, roundedInterest);

    }
}
