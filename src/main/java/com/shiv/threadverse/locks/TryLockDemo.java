package com.shiv.threadverse.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Demonstrates tryLock with timeout.
 */
public class TryLockDemo {

    private static final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) {

        Runnable task = () -> {

            try {
                if (lock.tryLock(2, TimeUnit.SECONDS)) {
                    try {
                        System.out.println(
                            Thread.currentThread().getName() + " acquired lock"
                        );
                        Thread.sleep(3000);
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println(
                        Thread.currentThread().getName() + " could NOT acquire lock"
                    );
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        new Thread(task, "Thread-1").start();
        new Thread(task, "Thread-2").start();
    }
}
