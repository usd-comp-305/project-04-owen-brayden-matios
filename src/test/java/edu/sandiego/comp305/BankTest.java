package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankTest {
    @Test
    public void testGetName(){
        Bank testBank = new Bank("Testing", Map.of(), Map.of()){};
        assertEquals("Testing", testBank.getName());
    }
}
