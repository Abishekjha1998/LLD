package org.producerConsumer;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueExample {
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

        Runnable producer = () -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    queue.put(i); // Blocks if full
                    System.out.println(Thread.currentThread().getName() + " Produced: " + i);
                }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        };

        Runnable consumer = () -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    int value = queue.take(); // Blocks if empty
                    System.out.println(Thread.currentThread().getName() + " Consumed: " + value);
                }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        };

        Thread p1 = new Thread(producer, "Producer-1");
        Thread c1 = new Thread(consumer, "Consumer-1");

        p1.start();
        c1.start();
    }
}
