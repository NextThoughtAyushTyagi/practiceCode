package com.practice.patterns.Template;

import java.util.List;

public class LoanWorkFlow {

    private final List<LoanProcessingStep> loanProcessingStepList;

    public LoanWorkFlow(List<LoanProcessingStep> loanProcessingSteps) {
        this.loanProcessingStepList = loanProcessingSteps;
    }

    public void execute() {
        for (LoanProcessingStep step : loanProcessingStepList) {
            step.execute();
        }
    }

}
