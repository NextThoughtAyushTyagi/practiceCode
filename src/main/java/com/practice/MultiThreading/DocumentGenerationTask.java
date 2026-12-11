package com.practice.MultiThreading;

public class DocumentGenerationTask implements Runnable{

    @Override
    public void run() {
        System.out.println("Running via Runnable ...");
    }
}
