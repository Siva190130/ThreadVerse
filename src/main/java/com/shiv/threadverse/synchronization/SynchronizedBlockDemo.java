package com.shiv.threadverse.synchronization;

public class SynchronizedBlockDemo {

    private int count = 0;
    private final Object lock = new Object();

    public void increment() {
        synchronized (lock) {
            count++;
        }
    }
    
    public static void main(String[] args) throws InterruptedException {

    	SynchronizedBlockDemo demo =new SynchronizedBlockDemo();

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
