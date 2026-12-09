package com.practice.patterns.Template;

public class LoanEligibilityStep implements LoanProcessingStep {

    @Override
    public void execute() {
        System.out.println("Loan Eligibility executed");
    }
}