package org.ticket;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class WithdrawlAmount {
    float balance = 1500;
    private final Lock lock= new ReentrantLock();
    public void withdrawAmount(float amount){
        System.out.println(Thread.currentThread().getName()+" Trying to withdraw the amount "+amount);
        try {
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                if (amount <= balance) {
                    System.out.println(Thread.currentThread().getName() + " Successfully withdraw the amount " + amount);
                    try {
                        Thread.sleep(3000);

                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    }
                    finally {
                        lock.unlock();
                    }
                    balance -= amount;
                } else {
                    System.out.println(Thread.currentThread().getName() + " Insufficient balance " + amount);
                }
            }else{
                System.out.println(Thread.currentThread().getName()+" Could not aquire lock");
            }
        }catch (Exception e){
        Thread.currentThread().interrupt();
        }
    }
}
