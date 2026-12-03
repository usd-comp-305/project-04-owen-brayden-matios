package edu.sandiego.comp305;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankOfAmerica extends Bank {
    public BankOfAmerica(){
        super("BankOfAmerica", Map.of(), Map.of(), Map.of());
//        super("BankOfAmerica",
//                Map.of("SavingsAccount", Map.of(0.0, 0.0001, 50000.0, 0.0002)),
//                Map.of("CarLoan", Map.of(30, LOANSTUFF, 15, LOANSTUFF)),
//                Map.of("HouseLoan", Map.of(30, LOANSTUFF, 20, LOANSTUFF, 15, LOANSTUFF)));
    }
}

//Savings Account Rate: 0.01% APY under 50,000 balance
//                      0.02% APY over 50,000 balance
//Car Loan Rate: 7.375% Rate and 7.624 APR for 30-year loan
//               6.500% rate and 6.901 APR for 15-year loan
//House Loans Rate: 7.375% Rate and 7.623 APR for 30-year loan
//                  7.250% Rate and 7.531 APR for 20-year loan
//                  6.500% rate and 6.901 APR for 15-year loan
