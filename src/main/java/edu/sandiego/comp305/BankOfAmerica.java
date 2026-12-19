package edu.sandiego.comp305;

import java.util.Map;

public class BankOfAmerica extends Bank {
    public BankOfAmerica(){
        super("BankOfAmerica",
                Map.of(0.00, 0.0004),
                Map.of(0.00, 0.0001, 50000.00, 0.0002),
                Map.of(15, 0.07375, 20, 0.0725, 30, 0.065),
                Map.of(15, 0.065, 30, 0.07375));
    }
}
