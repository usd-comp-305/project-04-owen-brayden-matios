package edu.sandiego.comp305;

import javax.swing.*;
import java.util.Map;

public abstract class Bank {
    private final String name;

    private final Map<Double, Double> savingsRates;

    private final Map<Double, Double> checkingRates;

    private final Map<Integer, Double> mortgageRates;

    private final Map<Integer, Double> autoLoanRates;


    public Bank(final String name, final Map<Double, Double> savingsRates, final Map<Double, Double> checkingRates, final Map<Integer, Double> mortgageRates, final Map<Integer, Double> carLoanRates){
        this.name = name;
        this.savingsRates = Map.copyOf(savingsRates);
        this.checkingRates = Map.copyOf(checkingRates);
        this.mortgageRates = Map.copyOf(mortgageRates);
        this.autoLoanRates = Map.copyOf(carLoanRates);
    }

    public String getName(){
        return name;
    }

    public Double getRate(final String accountType, final Double balance) {
        double rate = 0.00;
        double minBalance = -1.00;
        if (accountType.equals("SavingsAccount")) {
            for (Double key : savingsRates.keySet()) {
                if (balance >= key && key > minBalance) {
                    minBalance = key;
                    rate = savingsRates.get(key);
                }
            }
            if(minBalance ==  -1.00){
                throw new IllegalArgumentException(
                        "Your balance does not meet the minimum " +
                                "balance requirements for a Savings Account");
            }
            return rate;
        } else if (accountType.equals("CheckingAccount")) {
            for (Double key : checkingRates.keySet()) {
                if (balance >= key && key > minBalance) {
                    minBalance = key;
                    rate = checkingRates.get(key);
                }
            }
            if(minBalance ==  -1.00){
                throw new IllegalArgumentException(
                        "Your balance does not meet the minimum " +
                                "balance requirements for a Savings Account");
            }
            return rate;
        } else{
            throw new IllegalArgumentException(
                    "Account type " + accountType
                            + "is not a valid account type.");
        }
    }

    public Double getRate(final String accountType, final int years) {
        double rate = 0.0;
        if (accountType.equals("Mortgage")) {
            for(int key : mortgageRates.keySet()){
                if (key == years){
                    rate = mortgageRates.get(key);
                    return rate;
                }
            }
        } else if (accountType.equals("AutoLoan")){
            for(int key : autoLoanRates.keySet()){
                if (key == years){
                    rate = autoLoanRates.get(key);
                    return rate;
                }
            }
        } else {
            throw new IllegalArgumentException(
                    "Account type " + accountType
                            + " is not a valid account type.");
        }
        throw new IllegalArgumentException(
                "Your number of years does not meet the " +
                        "year requirements for a loan plan");
    }
}
