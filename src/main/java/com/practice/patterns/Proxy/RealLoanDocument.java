package com.practice.patterns.Proxy;

public class RealLoanDocument implements LoanDocument {


    private String documentName;

    public RealLoanDocument(String documentName) {
        this.documentName = documentName;
        loadDocument();
    }

    private void loadDocument() {
        System.out.println("Loading document from external storage: "
                + documentName);
    }

    @Override
    public void display() {
        System.out.println("Doc Name " + documentName);
    }
}
