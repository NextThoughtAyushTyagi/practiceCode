package com.practice.patterns.Proxy;

public class LoanDocumentProxy implements LoanDocument {

    private String documentName;

    private RealLoanDocument realDocument;

    public LoanDocumentProxy(String documentName) {
        this.documentName = documentName;
    }

    @Override
    public void display() {

        if (realDocument == null) {
            System.out.println("Actual loading about to happen !!!!");
            realDocument = new RealLoanDocument(documentName);
        }

        realDocument.display();
    }
}
