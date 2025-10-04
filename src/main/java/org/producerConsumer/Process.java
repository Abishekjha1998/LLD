package org.producerConsumer;

public class Process {
    public static void main(String[] args) throws InterruptedException {
//        Buffer buffer = new Buffer(5);
//
//
//        System.out.println("result with Runnable");
//        Runnable produce = ()->{
//          for(int i=1;i<=10;i++){
//              try {
//                  System.out.println(Thread.currentThread().getName()+" -> Producer Thread running");
//                  buffer.producer(i);
//              } catch (InterruptedException e) {
//                  System.out.println("Exception occurred in main producer call : "+Thread.currentThread().getName());
//              }
//          }
//        };
//        Runnable consume = ()->{
//            for(int i=1;i<=10;i++){
//                try {
//                    System.out.println(Thread.currentThread().getName()+" -> Consumer Thread running");
//                    buffer.consumer();
//                } catch (InterruptedException e) {
//                    System.out.println("Exception occurred in main consumer call : "+Thread.currentThread().getName());
//                }
//            }
//        };
//        Thread producer= new Thread(produce);
//        Thread consumer= new Thread(consume);
//        Thread producer1= new Thread(produce);
//        Thread consumer1= new Thread(consume);
//        Thread producer2= new Thread(produce);
//        Thread consumer2= new Thread(consume);
//        Thread producer3= new Thread(produce);
//        Thread consumer3= new Thread(consume);
//        Thread producer4= new Thread(produce);
//        Thread consumer4= new Thread(consume);
//        Thread producer5= new Thread(produce);
//        Thread consumer5= new Thread(consume);
//        Thread producer6= new Thread(produce);
//        Thread consumer6= new Thread(consume);
//
//        consumer.start();
//        producer.start();
//        consumer1.start();
//        producer1.start();
//        consumer2.start();
//        producer2.start();
//        consumer3.start();
//        producer3.start();
//        consumer4.start();
//        producer4.start();
//        consumer5.start();
//        producer5.start();
//        consumer6.start();
//        producer6.start();

        Buffer buffer = new Buffer(2);

        // Fill buffer so producers block immediately
        buffer.producer(1);
        buffer.producer(2);

        // Start producers that will instantly block (buffer already full)
        Thread p1 = new Thread(() -> {
            try { buffer.producer(3); System.out.println(Thread.currentThread().getName()+" P1 done"); } catch (Exception ignored) {}
        });
        Thread p2 = new Thread(() -> {
            try { buffer.producer(4); System.out.println(Thread.currentThread().getName()+" done"); } catch (Exception ignored) {}
        });

        // Start consumers that will also block (but they start AFTER producers)
        Thread c1 = new Thread(() -> {
            try { buffer.consumer(); System.out.println(Thread.currentThread().getName()+" done"); } catch (Exception ignored) {}
        });
        Thread c2 = new Thread(() -> {
            try { buffer.consumer(); System.out.println(Thread.currentThread().getName()+" done"); } catch (Exception ignored) {}
        });

        p1.start();
        p2.start();
        c1.start();
        c2.start();

        // Join all threads — you'll see they never finish
        p1.join();
        p2.join();
        c1.join();
        c2.join();

        System.out.println("This will never print — DEADLOCK!");

    }
}
