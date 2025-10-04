package org.example;

public class Test extends Thread implements Runnable{
    @Override
    public void run(){
        for(int i=0;i<1;i++) {
            System.out.println("count "+i+" Thread started Thread Name : "+Thread.currentThread().getName());
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Trhead finished : "+Thread.currentThread().getName());
        }
    }
}
