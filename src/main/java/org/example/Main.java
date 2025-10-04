package org.example;


import org.ticket.*;

import java.util.HashMap;
import java.util.Map;


public class Main {
    public static void main(String[] args) throws InterruptedException {


//        SharedQueue sharedQueue = new SharedQueue();
//        Runnable producer = () -> {
//            for (int i = 0; i < 10; i++) {
//                try {
//                    sharedQueue.producer(i);
//                    System.out.println("Produced: " + i);
//                } catch (Exception ignored) {
//
//                }
//            }
//        };
//        Runnable consumer = () -> {
//            for (int i = 0; i < 10; i++) {
//                try {
//                    sharedQueue.consumer(i);
//                    System.out.println("Consumed: " + i);
//                }catch (Exception ignored){
//
//                }
//            }
//        };
//        HashMap<Integer,Integer> map=new HashMap<>();
//        map.put(1,1);
//        System.out.println("A".hashCode());  // Output: 1
        Car car = new Audi();
        System.out.println(car.wheelsDrive(CarTypeEnum.THAR));
        Audi audi= new Audi();
        audi.printMethod();




//        Thread th=new Thread(producer);
//        Thread th2=new Thread(consumer);
//        th.start();
//        th2.start();
//        th.join();
//        th2.join();

    }
}