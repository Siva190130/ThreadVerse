package com.shiv.threadverse.locks;

/**
 * Demonstrates synchronization using the synchronized keyword.
 */
public class SynchronizedCounter {

    private int count = 0;

    // Object-level lock on 'this'
    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) throws InterruptedException {

        SynchronizedCounter counter = new SynchronizedCounter();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final count (synchronized): " + counter.getCount());
    }
}
