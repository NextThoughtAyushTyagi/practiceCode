package com.practice.patterns.Decorator;

public class MilkDecorator implements Coffee {

    private Coffee coffee;

    public MilkDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public Double getCost() {
        return coffee.getCost() + 20;
    }

    public String getDescription() {
        return coffee.getDescription() + " Milk";
    }
}
