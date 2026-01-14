package com.shiv.threadverse.coordination;

public class SleepDemo {

    public static void main(String[] args) {

        System.out.println("Task started");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Task resumed after sleep");
    }
}
