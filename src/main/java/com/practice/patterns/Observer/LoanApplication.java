package com.practice.patterns.Observer;

import java.util.ArrayList;
import java.util.List;

public class LoanApplication {

    private List<LoanObserver> observerList = new ArrayList<>();

    public void addObserver(LoanObserver loanObserver) {
        observerList.add(loanObserver);
    }

    public void approve(String loanApplicationId) {
        System.out.println("Loan approved for : " + loanApplicationId);

       for(LoanObserver observer : observerList){
           observer.update(loanApplicationId);
       }
    }

}
