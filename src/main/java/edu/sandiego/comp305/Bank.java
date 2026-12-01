package edu.sandiego.comp305;

import java.util.List;
import java.util.Map;
import java.util.Set;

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

//    public Set<String> getAccountTypes(){
//        return rates.keySet();
//    }
//
//    public List<Double> getRate(final String accountType){
//        final List<Double> rate = rates.get(accountType);
//        if(rate == null){
//            throw new IllegalArgumentException(
//                    "Account type " + accountType
//                    + " is not a valid account type.");
//        }
//        return rate;
//    }
}
