package org.rateLimitter;

import java.time.Instant;
import java.util.LinkedList;
import java.util.Queue;

public class LeakyBucket {
    private final int capacityOfBucket; // defines the maximum capacity of bucket
    private final int rateOfLeak; //Defies the rate of leak in bucket eg x number of request
    private Queue<Instant> bucket; // it will contain the timestamp of request
    private Instant lastLeakTimestamp;   // Last time we leaked from the bucket

    public LeakyBucket(int capacityOfBucket, int rateOfLeak) {
        this.capacityOfBucket = capacityOfBucket;
        this.rateOfLeak = rateOfLeak;
        this.bucket = new LinkedList<>();
        this.lastLeakTimestamp = Instant.now();
    }

    public boolean allowRequest(){
        leak();  // First, leak out any requests based on elapsed time
        System.out.println("[ "+Instant.now()+" ] Before allow request the bucket size is "+bucket.size());
        if(bucket.size()>=capacityOfBucket) {
            System.out.println("[ "+Instant.now()+" ] Bucket is full request REJECTED "+bucket.size());
            return false;
        }
        System.out.println("[ "+Instant.now()+" ] Request ACCEPTED Bucket size is "+bucket.size());

        bucket.offer(Instant.now());
        return  true;
    }

    public void leak(){
        Instant now= Instant.now();
        long elapsedMillis = now.toEpochMilli() - lastLeakTimestamp.toEpochMilli();
        int leakedItem = (int)((elapsedMillis / 1000.0) * rateOfLeak);
        System.out.println("[ "+Instant.now()+" ] Item to be leaked from bucket: "+leakedItem +" and bucket size: "+bucket.size());
        for(int i=0;i<leakedItem && !bucket.isEmpty();i++){
            bucket.poll();
        }
        System.out.println("[ "+Instant.now()+" ] Bucket size post leaked : "+bucket.size());
        lastLeakTimestamp=now;
    }
}
