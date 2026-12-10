package com.practice.patterns.Proxy;

public class RemoteCreditBureauProxy implements CreditBureauScore {

    private final String endpoint;

    public RemoteCreditBureauProxy(String endpoint) {
        this.endpoint = endpoint;
    }

    @Override
    public int fetchCreditScore(String panNumber) {
        System.out.println("Preparing HTTP request...");
        System.out.println("Calling remote endpoint: " + endpoint);
        RemoteCreditBureauService creditBureauService = new RemoteCreditBureauService();
        int score = creditBureauService.fetchCreditScore("Abdfdfr5dd");
        System.out.println("Received remote response.");
        return score;
    }
}
