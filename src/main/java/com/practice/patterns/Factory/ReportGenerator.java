package com.practice.patterns.Factory;

public abstract class ReportGenerator {

    public abstract Report createReport();

    public void generateReport(){
        Report report = createReport();
        report.generate();
    }
}
