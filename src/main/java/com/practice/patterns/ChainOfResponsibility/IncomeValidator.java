package com.practice.patterns.ChainOfResponsibility;

public class IncomeValidator extends LoanHandler {

    @Override
    public boolean handle(LoanApplication loanApplication) {

        System.out.println("Validating Income");
        if (loanApplication.getMonthlyIncome() == null || loanApplication.getMonthlyIncome() <= 0) {
            System.out.println("Validation Rejected : Missing Monthly Income");
            return false;
        }
        System.out.println("Monthly Income validated successfully !!!");
        return forward(loanApplication);
    }
}
