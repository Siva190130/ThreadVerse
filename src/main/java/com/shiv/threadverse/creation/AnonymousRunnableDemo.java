package com.shiv.threadverse.creation;

/**
 * Demonstrates an anonymous Runnable.
 * Useful for short-lived, one-off tasks.
 */
public class AnonymousRunnableDemo {

    public static void main(String[] args) {

        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println(
                    "Anonymous task running in " +
                    Thread.currentThread().getName()
                );
            }
        });

        worker.setName("Anonymous-Worker");
        worker.start();

        System.out.println(
            "Main thread: " + Thread.currentThread().getName()
        );
    }
}
