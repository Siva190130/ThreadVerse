package com.shiv.threadverse.creation;

/**
 * A custom thread created by extending the Thread class.
 * 
 * This approach tightly couples the task with the thread itself.
 * Primarily used for learning and simple demonstrations.
 */
public class ExtendingThreadDemo extends Thread {

    /**
     * The job executed by this thread.
     * The JVM calls run() internally when start() is invoked.
     */
    @Override
    public void run() {
        System.out.println(
            "Thread executing: " + Thread.currentThread().getName()
        );
    }

    public static void main(String[] args) {

        // Creating a thread object
        ExtendingThreadDemo thread = new ExtendingThreadDemo();

        // Naming the thread (always a good practice)
        thread.setName("Extending-Thread-1");

        // Starting the thread (creates a new call stack)
        thread.start();

        // This line executes on the main thread
        System.out.println(
            "Main executing: " + Thread.currentThread().getName()
        );
    }
}
