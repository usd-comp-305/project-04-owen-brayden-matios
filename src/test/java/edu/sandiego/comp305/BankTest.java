package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankTest {
    @Test
    public void testGetName(){
        Bank testBank = new Bank("Testing", Map.of(), Map.of(), Map.of()){};
        assertEquals("Testing", testBank.getName());
    }

    @Test
    public void testGetRateOnInvalidAccountType() {
        Bank testBank = new Bank("Testing", Map.of(), Map.of(), Map.of()){};
        assertThrows(IllegalArgumentException.class, () -> testBank.getRate("Checking", 1000.00));
    }

    @Test
    public void testGetSavingsRateFirstKey(){
        Bank testBank = new Bank("Testing", Map.of(0.0, 0.001), Map.of(), Map.of()){};
        assertEquals(0.001, testBank.getRate("SavingsAccount", 0.0));
    }

}
