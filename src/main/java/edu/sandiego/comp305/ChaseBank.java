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

//Savings Account Rate: 0.01% APY
//Car Loan Rate: 6.04% new car $45,000 over 60 months
//               6.09% used car $30,000 over 60 months
//House Loans Rate: 6.990% Rate and 7.076 APR for 30-year loan
//                  6.250% rate and 6.411 APR for 15-year loan
