package com.practice.patterns.Factory;

public class PdfReportGenerator extends ReportGenerator{

    @Override
    public Report createReport() {
        return new PdfReport();
    }
}
