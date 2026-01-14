package com.shiv.threadverse.creation;

/**
 * A task that can be executed by any thread.
 * 
 * This class represents ONLY the work,
 * not the thread that executes it.
 */
class RunnableTask implements Runnable {

    private final String taskName;

    public RunnableTask(String taskName) {
        this.taskName = taskName;
    }

    /**
     * Contains the business logic of the task.
     * This method is invoked by the thread executing this Runnable.
     */
    @Override
    public void run() {
        System.out.println(
            "Task [" + taskName + "] executed by " +
            Thread.currentThread().getName()
        );
    }
}

/**
 * Demonstrates executing a Runnable using Thread.
 */
public class RunnableDemo {

    public static void main(String[] args) {

        Runnable task = new RunnableTask("Data-Processing");

        Thread worker = new Thread(task);
        worker.setName("Worker-Thread-1");

        worker.start();

        System.out.println(
            "Main thread: " + Thread.currentThread().getName()
        );
    }
}
