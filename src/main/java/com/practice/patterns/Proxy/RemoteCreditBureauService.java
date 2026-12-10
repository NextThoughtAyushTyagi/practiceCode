package com.practice.patterns.Proxy;

public class RemoteCreditBureauService implements CreditBureauScore {

    @Override
    public int fetchCreditScore(String panNumber) {
        System.out.println("Fetching the credit score via http method for Pan : " + panNumber);
        return 700;
    }
}
