package edu.sandiego.comp305;

import java.util.Map;

public abstract class Bank {
    private String namel;

    private Map<String, Double> rates;

    public Bank(final String name, final Map<String, Double> rates){
        this.name = name;
        this.rates = Map.copyOf(rates);
    }

    public String getName(){
        return name;
    }

    public double getRate(final String accountType){
        final Double rate = rates.get(accountType);
        if(rate == null){
            throw new IllegalArgumentException(
                    "Account type " + accountType
                    + " is not a valid account type.");
        }
        return rate;
    }
}
