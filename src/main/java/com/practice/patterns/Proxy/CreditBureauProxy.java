package com.practice.patterns.Proxy;

public class CreditBureauProxy implements CreditBureau {

    private final CreditBureau creditBureau;

    public CreditBureauProxy(CreditBureau realCreditBureau) {
        this.creditBureau = realCreditBureau;
    }

    @Override
    public void fetchCreditScore(String panNumber) {

        System.out.println("Checking user authorization...");

        boolean authorized = true; // Simulated check

        if (!authorized) {
            System.out.println("Access denied!");
            return;
        }

        System.out.println("Authorization successful.");

        creditBureau.fetchCreditScore(panNumber);
    }
}
