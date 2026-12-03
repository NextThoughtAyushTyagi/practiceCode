package com.practice.patterns.Factory;

public class ExcelReportGenerator extends ReportGenerator{

    @Override
    public Report createReport() {
        return new ExcelReport();
    }
}
