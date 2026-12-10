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

//Savings Account Rate: 0.26% APY for < $100,000
//                      1.02% APY for $100,000 < x < $500,000
//                      2.01% APY for $500,000 < x < $1,000,000
//                      2.51% APY for > $1,000,000
//                         ^ These are very likely wrong will do more research
//Car Loan Rate: 6.04% new car $45,000 over 60 months
//               6.09% used car $30,000 over 60 months
//House Loans Rate: 6.990% Rate and 7.076 APR for 30-year loan
//                  6.250% rate and 6.411 APR for 15-year loan
