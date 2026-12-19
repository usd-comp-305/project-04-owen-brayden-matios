package edu.sandiego.comp305;

import java.util.Map;

public class ChaseBank extends Bank {
    public ChaseBank(){
        super("Chase",
                Map.of(0.00, 0.01),
                Map.of(0.00, 0.01),
                Map.of(15, 0.0625, 30, 0.0699),
                Map.of(5, 0.0609));
    }
}
