package com.shiv.threadverse.synchronization;

public class RaceConditionDemo {

    private int count = 0;

    public void increment() {
        count++; // NOT atomic
    }

    public static void main(String[] args) throws InterruptedException {

        RaceConditionDemo demo = new RaceConditionDemo();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                demo.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                demo.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final count: " + demo.count);
    }
}
