package edu.sandiego.comp305;

import org.junit.jupiter.api.*;

import static org.mockito.Mockito.mock;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {


    private Bank fakeBank;

    @BeforeEach
    void setUp() {
        fakeBank = mock(Bank.class);
    }

    @Test
    void testRealValidAccount() {
        final BankAccount account = new FakeBankAccount(430.0,5, fakeBank);

        assertEquals(430.0, account.getAmount());
        assertEquals(5, account.getYears());
        assertEquals(fakeBank, account.getBank());
    }

    @Test
    void testInvalidBank() {
        assertThrows(IllegalArgumentException.class, () -> {
            new FakeBankAccount(430.0, 5, null);
        });
    }

    @Test
    void testNegativeMoney() {
        assertThrows(IllegalArgumentException.class, () -> {
            new FakeBankAccount(-430.0, 5, fakeBank);
        });
    }

    @Test
    void testNegativeYearsSet() {
        assertThrows(IllegalArgumentException.class, () -> {
            new FakeBankAccount(430, -5, fakeBank);
        });
    }



    private static class FakeBankAccount extends BankAccount {
        FakeBankAccount(final double amount, final int years,
                        final Bank bank) {
            super(amount, years, bank);
        }

        @Override
        public InvestmentResult calculateGrowth() {
            return new InvestmentResult(getAmount(), 0.0);
        }
    }
}
