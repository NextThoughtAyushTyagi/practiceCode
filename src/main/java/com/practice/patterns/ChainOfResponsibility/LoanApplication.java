package com.practice.patterns.ChainOfResponsibility;

public class LoanApplication {


    private String name;
    private String panNumber;

    private Double monthlyIncome;

    public LoanApplication(String name, String panNumber, Double monthlyIncome) {
        this.name = name;
        this.panNumber = panNumber;
        this.monthlyIncome = monthlyIncome;
    }

    public String getName(){
        return name;
    }

    public String getPanNumber(){
        return panNumber;
    }

    public Double getMonthlyIncome(){
        return monthlyIncome;
    }

}
