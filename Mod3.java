package com.hostel;

import java.util.ArrayList;
import java.util.List;

class Mod3<T> {
    private List<T> list = new ArrayList<>();

    public void addItem(T item) {
        list.add(item);
    }

    public void displayItems() {
        System.out.println("Generic List Contents: " + list);
    }

    public void startThreadDemo() {
        Thread t = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Thread running: Step " + i);
                try { Thread.sleep(500); } catch (InterruptedException e) {}
            }
        });
        t.start();
        try { t.join(); } catch (InterruptedException e) {}
    }
}
