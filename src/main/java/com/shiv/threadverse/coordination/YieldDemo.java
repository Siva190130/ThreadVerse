package com.shiv.threadverse.coordination;

public class YieldDemo {

    public static void main(String[] args) {

        Runnable task = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(
                    Thread.currentThread().getName() + " - " + i
                );
                Thread.yield();
            }
        };

        new Thread(task, "Thread-A").start();
        new Thread(task, "Thread-B").start();
    }
}
