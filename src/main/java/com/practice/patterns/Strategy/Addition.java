package com.practice.patterns.Strategy;

public class Addition implements Operation {

    @Override
    public int execute(int a, int b) {
        return (a + b);
    }
}
