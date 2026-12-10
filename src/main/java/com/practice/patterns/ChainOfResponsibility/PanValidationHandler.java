package com.practice.patterns.ChainOfResponsibility;

public class PanValidationHandler extends LoanHandler {

    @Override
    public boolean handle(LoanApplication loanApplication) {

        System.out.println("Validating PAN Number");
        if (loanApplication.getPanNumber() == null || loanApplication.getPanNumber().isBlank()) {
            System.out.println("Validation Rejected : Missing PAN Number");
            return false;
        }
        System.out.println("PAN Number validated successfully !!!");
        return forward(loanApplication);
    }
}
