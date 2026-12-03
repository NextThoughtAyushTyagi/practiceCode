package com.practice.patterns.Factory;

public class ExcelReport implements Report{

    @Override
    public void generate() {
        System.out.println("Generating Excel Report");
    }
}