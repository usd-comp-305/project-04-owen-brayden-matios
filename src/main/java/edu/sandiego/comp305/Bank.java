package edu.sandiego.comp305;

import java.util.Map;
import java.util.TreeMap;

public abstract class Bank {
    private final String name;

    private final Map<Double, Double> savingsRates;

    private final Map<Double, Double> checkingRates;

    private final Map<Integer, Double> mortgageRates;

    private final Map<Integer, Double> autoLoanRates;


    public Bank(final String name,
                final Map<Double, Double> savingsRates,
                final Map<Double, Double> checkingRates,
                final Map<Integer, Double> mortgageRates,
                final Map<Integer, Double> carLoanRates){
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
            for (Map.Entry<Double, Double> entry
                    : savingsRates.entrySet()) {
                final Double key = entry.getKey();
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
            for (Map.Entry<Double, Double> entry
                    : checkingRates.entrySet()) {
                final Double key = entry.getKey();
                if (balance >= key && key > minBalance) {
                    minBalance = key;
                    rate = checkingRates.get(key);
                }
            }
            if(minBalance ==  -1.00){
                throw new IllegalArgumentException(
                        "Your balance does not meet the minimum " +
                                "balance requirements for a Checking Account");
            }
            return rate;
        } else{
            throw new IllegalArgumentException(
                    "Account type " + accountType
                            + "is not a valid account type.");
        }
    }

    public Double getRate(final String accountType, final int years) {
        if (accountType.equals("Mortgage")) {
            for (Map.Entry<Integer, Double> entry
                    : mortgageRates.entrySet()) {
                if (entry.getKey() == years) {
                    return entry.getValue();
                }
            }
        } else if (accountType.equals("AutoLoan")){
            for (Map.Entry<Integer, Double> entry
                    : autoLoanRates.entrySet()) {
                if (entry.getKey() == years) {
                    return entry.getValue();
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

    public Map<Integer, Double> getLoanRates(final String loanType) {
        final Map<Integer, Double> rates;
        if (loanType.equals("Mortgage")) {
            rates = mortgageRates;
        } else if (loanType.equals("AutoLoan")) {
            rates = autoLoanRates;
        } else {
            throw new IllegalArgumentException(
                    "Account type " + loanType
                            + " is not a valid loan type.");
        }
        return new TreeMap<>(rates);
    }
}
