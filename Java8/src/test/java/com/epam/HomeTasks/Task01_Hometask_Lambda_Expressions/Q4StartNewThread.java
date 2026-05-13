package com.epam.HomeTasks.Task01_Hometask_Lambda_Expressions;

public class Q4StartNewThread {
    public static void startNewThread() {
        Thread thread = new Thread(() -> {
            Thread.currentThread().setName("New Thread");
            for (int i = 1; i < 10; i++)
                System.out.println(Thread.currentThread().getName() + " " + i);
        });
        thread.start();
    }

    public static void main(String[] args) {
        Thread.currentThread().setName("Main Thread");
        for (int i = 11; i < 20; i++)
            System.out.println(Thread.currentThread().getName() + " " + i);
        startNewThread();
    }
}
