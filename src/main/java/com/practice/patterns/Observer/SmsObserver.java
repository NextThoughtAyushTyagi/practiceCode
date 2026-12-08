package com.practice.patterns.Observer;

public class SmsObserver implements LoanObserver {

    @Override
    public void update(String applicationId) {
        System.out.println("SMS sent for : " + applicationId);
    }
}
