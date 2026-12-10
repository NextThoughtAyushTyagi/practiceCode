package com.practice.patterns.ChainOfResponsibility;

public abstract class LoanHandler {

    protected LoanHandler nextHandler;

    public abstract boolean handle(LoanApplication loanApplication);

    public LoanHandler setNextHandler(LoanHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    protected boolean forward(LoanApplication loanApplication) {
        if (nextHandler == null) {
            return true;
        }
        return nextHandler.handle(loanApplication);
    }

}
