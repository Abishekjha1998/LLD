package org.ticket;

public class VolatileThread implements Runnable{
    private Counter counter;

    public VolatileThread(Counter counter) {
        this.counter=counter;
    }

    @Override
    public void run() {
       for(int i=0;i<1000;i++){
           counter.increament();
//           System.out.println(Thread.currentThread().getName()+" executing");
           try {
               Thread.sleep(1);
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }
    }
}
