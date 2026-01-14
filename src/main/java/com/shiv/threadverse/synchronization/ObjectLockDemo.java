package com.shiv.threadverse.synchronization;

public class ObjectLockDemo {

    public synchronized void task() {
        System.out.println(Thread.currentThread().getName() + " executing");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public static void main(String args[]) {
    	
    	ObjectLockDemo obj1 = new ObjectLockDemo();
    	ObjectLockDemo obj2 = new ObjectLockDemo();

    	new Thread(obj1::task, "Thread-1").start();
    	new Thread(obj2::task, "Thread-2").start();
    	
    	System.out.println("Current thred running;-"+Thread.currentThread());
    	
    }
}
