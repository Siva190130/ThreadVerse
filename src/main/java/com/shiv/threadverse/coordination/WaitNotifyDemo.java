package com.shiv.threadverse.coordination;

class MessageBox {

    private String message;
    private boolean hasMessage = false;

    public synchronized void produce(String msg) throws InterruptedException {

        while (hasMessage) {
            wait(); // wait until consumer consumes
        }

        message = msg;
        hasMessage = true;
        System.out.println("Produced: " + msg);

        notify(); // wake consumer
    }

    public synchronized String consume() throws InterruptedException {

        while (!hasMessage) {
            wait(); // wait until producer produces
        }

        hasMessage = false;
        System.out.println("Consumed: " + message);

        notify(); // wake producer
        return message;
    }
}


class Producer implements Runnable {

    private final MessageBox box;

    public Producer(MessageBox box) {
        this.box = box;
    }

    @Override
    public void run() {
        try {
            box.produce("Hello from Producer");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Consumer implements Runnable {

    private final MessageBox box;

    public Consumer(MessageBox box) {
        this.box = box;
    }

    @Override
    public void run() {
        try {
            box.consume();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


public class WaitNotifyDemo {

    public static void main(String[] args) {

        MessageBox box = new MessageBox();

        new Thread(new Producer(box), "Producer").start();
        new Thread(new Consumer(box), "Consumer").start();
    }
}
