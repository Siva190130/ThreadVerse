package com.shiv.threadverse.coordination;

/**
 * Demonstrates thread coordination using join().
 */
public class JoinDemo {

    public static void main(String[] args) throws InterruptedException {

        Thread worker = new Thread(() -> {
            System.out.println("Worker started");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Worker finished");
        });

        worker.start();

        // Main thread waits for worker to finish
        worker.join();

        System.out.println("Main resumes after worker");
    }
}
