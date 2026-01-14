package com.shiv.threadverse.locks;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Demonstrates ReadWriteLock usage.
 */
public class ReadWriteLockDemo {

    private int value = 0;

    private final ReadWriteLock rwLock =
            new ReentrantReadWriteLock();

    public void read() {
        rwLock.readLock().lock();
        try {
            System.out.println(
                Thread.currentThread().getName() + " reading value: " + value
            );
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            rwLock.readLock().unlock();
        }
    }

    public void write(int newValue) {
        rwLock.writeLock().lock();
        try {
            System.out.println(
                Thread.currentThread().getName() + " writing value: " + newValue
            );
            value = newValue;
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            rwLock.writeLock().unlock();
        }
    }

    public static void main(String[] args) {

        ReadWriteLockDemo demo = new ReadWriteLockDemo();

        new Thread(demo::read, "Reader-1").start();
        new Thread(demo::read, "Reader-2").start();
        new Thread(() -> demo.write(10), "Writer").start();
    }
}
