package org.rateLimitter;

import java.time.Instant;
import java.util.Random;

public class RateLimiter {
    public static void main(String[] args) throws InterruptedException {
        LeakyBucket leakyBucket = new LeakyBucket(10,2);
        for(int i=0;i<10;i++){
            leakyBucket.allowRequest();
        }
        leakyBucket.allowRequest();
        leakyBucket.allowRequest();
    }
}
