package com.practice.patterns.Strategy;

public class Calculator {

    private final Operation operation;

    public Calculator(Operation operation) {
        this.operation = operation;
    }

    public int calculate(int a, int b) {
        return operation.execute(a, b);
    }
}
