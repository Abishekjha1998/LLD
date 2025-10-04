package org.ticket;

public class MyThread extends Thread{
    private Counter counter;
//    public MyThread(WithdrawlAmount counter){
//        this.counter=counter;
//    }
    @Override
    public void run(){
        for(int i=0;i<1000;i++){
            counter.increament();
        }
    }
}
