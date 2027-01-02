package com.learning.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MultithreadingDemo {
    public static void main(String[] args) throws InterruptedException {
        // ExecutorService manages a pool of worker threads.
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            for (int task = 1; task <= 4; task++) {
                int taskId = task;
                executor.submit(() ->
                        System.out.println("Task " + taskId + " handled by "
                                + Thread.currentThread().getName()));
            }
        } finally {
            executor.shutdown();
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        }
    }
}
