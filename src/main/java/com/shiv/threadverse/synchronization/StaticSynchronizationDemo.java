package com.shiv.threadverse.synchronization;

public class StaticSynchronizationDemo {
	
	 public static synchronized void staticTask() {
	        System.out.println(Thread.currentThread().getName() + " entered");
	        try {
	            Thread.sleep(10000);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Thread(StaticSynchronizationDemo::staticTask, "Thread-A").start();
		new Thread(StaticSynchronizationDemo::staticTask, "Thread-B").start();
	}

}
