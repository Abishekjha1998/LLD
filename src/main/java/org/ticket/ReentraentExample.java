package org.ticket;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentraentExample {
    private final Lock lock=new ReentrantLock();
    public void outerMethod(){
        lock.tryLock();
        try{
//            Thread.sleep(1000);
            System.out.println("outer method is calling inner method");
            innerMethod();
        } finally {
            lock.unlock();
        }
    }
    public void innerMethod(){
        lock.tryLock();
        try {
//            Thread.sleep(1000);
            System.out.println("Inner method is calling outer method");
            outerMethod();
        }catch (Exception e){
            Thread.currentThread().interrupt();
        }
        finally {
            lock.unlock();
        }
    }
}
