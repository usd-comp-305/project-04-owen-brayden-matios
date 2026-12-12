package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class CheckingAccountTest {
    private Bank fakeBank;

    @BeforeEach
    void setUp(){
        fakeBank = new FakeBank(Map.of("checking", 0.01));
    }

    @Test
    void testAccurateGrowthRate() {

        final CheckingAccount account = new CheckingAccount(430.0, 5, fakeBank);

        final InvestmentResult result = account.calculateGrowth();

        assertEquals(451.934, result.getFinalBalance(), 0.001);
        assertEquals(21.934, result.getTotalInterest(), 0.001);
    }

    private static class FakeBank extends Bank {
        FakeBank(final Map<String, Double> rates) {
            super("Fake Bank", rates);
        }
    }

}
