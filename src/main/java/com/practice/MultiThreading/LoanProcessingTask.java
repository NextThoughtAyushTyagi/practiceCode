package com.practice.MultiThreading;

public class LoanProcessingTask extends Thread{

    @Override
    public void run() {
        System.out.println("Running via Thread Class ...");
//        super.run();
    }
}
