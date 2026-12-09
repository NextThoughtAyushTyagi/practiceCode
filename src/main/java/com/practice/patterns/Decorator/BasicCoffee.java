package com.practice.patterns.Decorator;

public class BasicCoffee implements Coffee {

    @Override
    public Double getCost() {
        return 100.00;
    }

    @Override
    public String getDescription() {
        return "Basic Coffee";
    }
}
