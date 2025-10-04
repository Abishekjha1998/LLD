package org.ticket;

public class Counter {
    private volatile int count = 0;


//    public Counter(int count) {
//        this.count = count;
//    }

    public synchronized void increament() {
//         System.out.println(count+" "+Thread.currentThread().getName()+" executing");
        count++;
    }

    void decrement() {
        count--;
    }

    public int getCount() {
        return count;
    }
}
