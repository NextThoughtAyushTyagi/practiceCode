package com.practice.patterns.Template;

public class LoanValidationStep implements LoanProcessingStep {

    @Override
    public void execute() {
        System.out.println("Loan Validation executed");
    }
}
