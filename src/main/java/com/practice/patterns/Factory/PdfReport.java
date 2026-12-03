package com.practice.patterns.Factory;

public class PdfReport implements Report{

    @Override
    public void generate() {
        System.out.println("Generating PDF Report");
    }
}
