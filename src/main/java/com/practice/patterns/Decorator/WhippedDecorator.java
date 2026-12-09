package com.practice.patterns.Decorator;

public class WhippedDecorator implements Coffee {

    private Coffee coffee;

    public WhippedDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public Double getCost() {
        return coffee.getCost() + 50;
    }

    public String getDescription() {
        return coffee.getDescription() + " Whipped";
    }
}
