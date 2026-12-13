package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankTest {
    @Test
    public void testGetName(){
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(),
                Map.of(),
                Map.of()){};
        assertEquals("Testing",
                testBank.getName());
    }

    @Test
    public void testGetRateOnInvalidAccountType() {
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(),
                Map.of(),
                Map.of()) {};
        assertThrows(IllegalArgumentException.class,
                () -> testBank.getRate("Checking", 1000.00));
    }

    @Test
    public void testGetSavingsRateFirstKey(){
        final Bank testBank = new Bank("Testing",
                Map.of(0.0, 0.001),
                Map.of(),
                Map.of(),
                Map.of()) {};
        assertEquals(0.001,
                testBank.getRate("SavingsAccount", 0.0));
    }

    @Test
    public void testGetSavingsRateThirdKey(){
        final Bank testBank = new Bank("Testing",
                Map.of(0.0, 0.001, 100.00, 0.002, 10000.00, 0.05),
                Map.of(),
                Map.of(),
                Map.of()) {};
        assertEquals(0.05,
                testBank.getRate("SavingsAccount", 20000.00));
    }

    @Test
    public void testSavingsNotMeetingMinimumBalanceReq(){
        final Bank testBank = new Bank("Testing",
                Map.of(10000.00, 0.01, 200000.00, 0.02),
                Map.of(),
                Map.of(),
                Map.of()) {};
        assertThrows(IllegalArgumentException.class,
                () -> testBank.getRate("SavingsAccount", 500.0));
    }

    @Test
    public void testGetRateOnInvalidAccountType2() {
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(),
                Map.of(),
                Map.of()) {};
        assertThrows(IllegalArgumentException.class,
                () -> testBank.getRate("BananaAccount", 12));
    }

    @Test
    public void testGetMortgageRateFirstKey(){
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(),
                Map.of(1, 0.02),
                Map.of()) {};
        assertEquals(0.02,
                testBank.getRate("Mortgage", 1));
    }

    @Test
    public void testGetMortgageRateFourthKey(){
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(),
                Map.of(1, 0.02, 2, 0.05, 5, 0.12, 10, 0.43),
                Map.of()) {};
        assertEquals(0.43,
                testBank.getRate("Mortgage", 10));
    }

    @Test
    public void testGetMortgageRateOnInvalidYearDuration(){
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(),
                Map.of(1, 0.02),
                Map.of()) {};
        assertThrows(IllegalArgumentException.class,
                () -> testBank.getRate("Mortgage", 5));
    }

    @Test
    public void testAutoLoanRateFirstKey(){
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(),
                Map.of(),
                Map.of(8, 0.012, 20, 0.25)) {};
        assertEquals(0.012,
                testBank.getRate("AutoLoan", 8));
    }

    @Test
    public void testGetAutoLoanRateSecondKey(){
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(),
                Map.of(),
                Map.of(5, 0.002, 12, 0.13, 15, 0.4321)) {};
        assertEquals(0.13,
                testBank.getRate("AutoLoan", 12));
    }

    @Test
    public void testGetAutoLoanRateOnInvalidYearDuration(){
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(),
                Map.of(),
                Map.of(1, 0.03, 4, 2.32)) {};
        assertThrows(IllegalArgumentException.class,
                () -> testBank.getRate("AutoLoan", 5));
    }

    @Test
    public void testGetCheckingRateFirstKey(){
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(0.00, 0.003, 5000.00, 0.02),
                Map.of(),
                Map.of()) {};
        assertEquals(0.003,
                testBank.getRate("CheckingAccount", 30.00));
    }

    @Test
    public void testGetCheckingRateThirdKey(){
        final Bank testBank = new Bank("Testing",
                Map.of(),
                Map.of(0.00, 0.003, 5000.00, 0.02, 75000.00, 0.12),
                Map.of(),
                Map.of()) {};
        assertEquals(0.12,
                testBank.getRate("CheckingAccount", 30000000.00));
    }

    @Test
    public void testCheckingNotMeetingMinimumBalanceReq(){
        final Bank testBank = new Bank("Testing",
                Map.of(25.00, 0.01),
                Map.of(501.00, 0.23, 76600.00, 0.33),
                Map.of(),
                Map.of()) {};
        assertThrows(IllegalArgumentException.class,
                () -> testBank.getRate("CheckingAccount", 500.0));
    }
}
