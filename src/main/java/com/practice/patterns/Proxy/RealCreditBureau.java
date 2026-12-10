package com.practice.patterns.Proxy;

public class RealCreditBureau implements CreditBureau {

    @Override
    public void fetchCreditScore(String panNumber) {
        System.out.println("Calling bureau to fetch the credit score ...");
    }
}
