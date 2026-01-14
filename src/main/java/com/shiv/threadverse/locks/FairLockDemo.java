package com.shiv.threadverse.locks;

import java.util.concurrent.locks.ReentrantLock;

/**
 * Demonstrates fairness in locks.
 */
public class FairLockDemo {

    // true = fair lock (FIFO)
    //private static final ReentrantLock lock = new ReentrantLock(true);

    // false = unfair lock (FIFO)
    private static final ReentrantLock lock = new ReentrantLock(false);
    
    public static void main(String[] args) {

        Runnable task = () -> {
            lock.lock();
            try {
                System.out.println(
                    Thread.currentThread().getName() + " acquired the lock"
                );
                Thread.sleep(5);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
            }
        };

        new Thread(task, "Thread-1").start();
        new Thread(task, "Thread-2").start();
        new Thread(task, "Thread-3").start();
    }
}
