package com.shiv.threadverse.locks;

import java.util.concurrent.locks.ReentrantLock;

/**
 * Demonstrates locking using ReentrantLock.
 */
public class ReentrantLockCounter {

    private int count = 0;

    // Explicit lock
    private final ReentrantLock lock = new ReentrantLock();

    public void increment() {

        lock.lock(); // acquire lock
        try {
            count++;
        } finally {
            lock.unlock(); // MUST be in finally
        }
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) throws InterruptedException {

        ReentrantLockCounter counter = new ReentrantLockCounter();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task, "Thread-A");
        Thread t2 = new Thread(task, "Thread-B");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final count (ReentrantLock): " + counter.getCount());
    }
}
