package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SavingsAccountTest {
    private Bank fakeBank;

    private static class FakeBank extends Bank {
        FakeBank(final Map<String, Double> rates) {
            super("Fake Bank", rates);
        }
    }

    @BeforeEach
    void setUp() {
        fakeBank = new FakeBank(Map.of("savings", 0.05));
    }

    @Test
    void testCalculateGrowth() {
        final SavingsAccount account = new SavingsAccount(430.0, 5, fakeBank);

        final InvestmentResult result = account.calculateGrowth();
        assertEquals(548.801, result.getFinalBalance(), 0.001);
        assertEquals(118.801, result.getTotalInterest(), 0.001);
    }

}
