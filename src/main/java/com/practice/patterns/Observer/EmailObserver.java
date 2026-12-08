package com.practice.patterns.Observer;

public class EmailObserver implements LoanObserver {

    @Override
    public void update(String applicationId) {
        System.out.println("Email sent for : " + applicationId);
    }
}
