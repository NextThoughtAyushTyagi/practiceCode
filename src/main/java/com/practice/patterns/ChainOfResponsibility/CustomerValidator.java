package com.practice.patterns.ChainOfResponsibility;

public class CustomerValidator extends LoanHandler {

    @Override
    public boolean handle(LoanApplication loanApplication) {

        System.out.println("Validating Customer");
        if (loanApplication.getName() == null || loanApplication.getName().isBlank()) {
            System.out.println("Validation Rejected : Missing Customer Name");
            return false;
        }
        System.out.println("Customer Name validated successfully !!!");
        return forward(loanApplication);
    }
}
