package dev.himanshu.multithreading.lock.readwritelock;

import java.util.Arrays;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class Menu {
    private volatile String[] items = {"Pizza", "Burger", "Pasta", "Salad"};
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    public String[] viewMenu() {
        lock.readLock().lock();
        try {
//            System.out.println("Menu viewed by a customer.");
//            return items;
            return Arrays.copyOf(items, items.length);
        } finally {
            lock.readLock().unlock();
        }
    }

    public void updateMenu(String[] newItems) {
        lock.writeLock().lock();
        try {
            System.out.println("Menu updated by the chef.");
            items = newItems;
        } finally {
            lock.writeLock().unlock();
        }
    }
}
