package edu.sandiego.comp305;

import java.util.Map;

public abstract class Bank {
    private final String name;

    private final Map<Double, Double> savingsRates;
    private final Map<Integer, Double> mortgageRates;
    private final Map<Integer, Double> carLoanRates;


    public Bank(final String name, final Map<Double, Double> savingsRates, final Map<Integer, Double> mortgageRates, final Map<Integer, Double> carLoanRates){
        this.name = name;
        this.savingsRates = Map.copyOf(savingsRates);
        this.mortgageRates = Map.copyOf(mortgageRates);
        this.carLoanRates = Map.copyOf(carLoanRates);
    }

    public String getName(){
        return name;
    }

    public Double getRate(final String accountType, final Double balance) {
        double rate = 0.0;
        if (accountType.equals("SavingsAccount")) {
            savingsRates.get(balance);
            //Stuff for choosing rate dependent on balance
        } else {
            throw new IllegalArgumentException(
                    "Account type " + accountType
                            + " is not a valid account type.");
        }
        return rate;
    }

    public Double getRate(final String accountType, final int years) {
        double rate = 0.0;
        if (accountType.equals("Mortgage")) {
            mortgageRates.get(years);
        } else if (accountType.equals("CarLoan")){
            carLoanRates.get(years);
        }else {
            throw new IllegalArgumentException(
                    "Account type " + accountType
                            + " is not a valid account type.");
        }
        return rate;
    }
}
