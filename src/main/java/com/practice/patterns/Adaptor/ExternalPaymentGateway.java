package com.practice.patterns.Adaptor;

public class ExternalPaymentGateway {

    public void makePayment(Double amount) {
        System.out.println("Amount : " + amount);
    }
}
