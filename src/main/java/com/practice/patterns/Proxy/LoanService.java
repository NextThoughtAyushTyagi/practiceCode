package com.practice.patterns.Proxy;

public class LoanService {

    private final CreditBureauScore bureauScore;

    public LoanService(CreditBureauScore bureauScore){
        this.bureauScore = bureauScore;
    }

    public int evaluateLoan(String panNumber){
       int score = bureauScore.fetchCreditScore(panNumber);
        System.out.println("In evaluateLoan Customer credit score: " + score);
        return score;
    }
}
