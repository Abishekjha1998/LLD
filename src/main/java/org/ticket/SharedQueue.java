package org.ticket;

import java.util.LinkedList;
import java.util.Queue;

public class SharedQueue {
    Queue<Integer> q= new LinkedList<>();
    final int capacity=2;
    public synchronized void producer(int value) throws InterruptedException {
        if(q.size()==capacity) {
            System.out.println("List is full please wait...."+Thread.currentThread().getName());
            wait();
        }
        q.add(value);
        System.out.println("produced "+value);
        notifyAll();
        Thread.sleep(1000);
    }
    public synchronized void consumer(int value) throws InterruptedException{
        if(q.isEmpty()){
            System.out.println("List is empty please wait...."+Thread.currentThread().getName());
            wait();
        }
        int consumed =q.poll();
        System.out.println("Consumed "+value);
        notifyAll();
        Thread.sleep(1000);
    }

}
