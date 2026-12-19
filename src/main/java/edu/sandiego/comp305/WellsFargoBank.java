package edu.sandiego.comp305;

import java.util.Map;

public class WellsFargoBank extends Bank {
    public WellsFargoBank(){
        super("Wells Fargo",
                Map.of(0.0, 0.0002, 25000.00, 0.0392),
                Map.of(0.0, 0.00),
                Map.of(15, 0.06411, 30, 0.0699),
                Map.of(5, 0.0609));
    }
}
