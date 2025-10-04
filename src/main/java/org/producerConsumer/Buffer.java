package org.producerConsumer;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Buffer {
    private final int BUFFER_SIZE;
    Queue<Integer> queue = new LinkedList<>();

    public Buffer(int bufferSize) {
        BUFFER_SIZE = bufferSize;
    }

    public synchronized void producer(int num) throws InterruptedException {
        while (queue.size() == BUFFER_SIZE) {
            System.out.println("Buffer Size is full please wait......" + Thread.currentThread().getName());
            wait();
            System.out.println("Waiting for the consumer to release the resources");
        }
        queue.add(num);
        System.out.println(Thread.currentThread().getName()+" Successfully produced : "+num);
        notifyAll();
    }

    public synchronized void consumer() throws InterruptedException{
        while(queue.isEmpty()){
            System.out.println("Buffer size is empty...."+ Thread.currentThread().getName());
            wait();
            System.out.println("Waiting for the producer to produce the resources");
        }
        int value=queue.poll();
        System.out.println(Thread.currentThread().getName()+" Successfully Consumed : " +value);
        notifyAll();
    }
}
