package com.shiv.threadverse.creation;

/**
 * Demonstrates thread creation using lambda expression.
 */
public class LambdaThreadDemo {

    public static void main(String[] args) {

        Thread worker = new Thread(() ->
            System.out.println(
                "Lambda task running in " +
                Thread.currentThread().getName()
            )
        );

        worker.setName("Lambda-Worker");
        worker.start();

        System.out.println(
            "Main thread: " + Thread.currentThread().getName()
        );
    }
}
