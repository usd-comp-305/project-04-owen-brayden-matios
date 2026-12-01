package edu.sandiego.comp305;

import java.util.Map;

public abstract class Bank {
    private final String name;

    private final Map<String, Map<Double, Double>> savingsRates;
    private final Map<String, Map<Integer, Double>> loanRates;

    public Bank(final String name, final Map<String, Map<Double, Double>> savingsRates, final Map<String, Map<Integer, Double>> loanRates){
        this.name = name;
        this.savingsRates = Map.copyOf(savingsRates);
        this.loanRates = Map.copyOf(loanRates);
    }

    public String getName(){
        return name;
    }

    public Double getRate(final String accountType, final Double balance) {
        double rate = 0.0;
        if (accountType.equals("SavingsAccount")){
            Map<Double, Double> rates = savingsRates.get(accountType);
            //Stuff for choosing rate dependent on balance
        } else if (accountType.equals("CarLoan") || accountType.equals("HouseLoan")) {
            Map<Integer, Double> rates = loanRates.get(accountType);
            //Stuff for choosing rate dependent on year
        } else {
            throw new IllegalArgumentException(
                    "Account type " + accountType
                            + " is not a valid account type.");
        }
        return rate;
    }
}
