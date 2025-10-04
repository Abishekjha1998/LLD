package org.rateLimitter;

import java.time.Instant;

public class TokenBucket {
    private final int bucketCapacity; // Maximum number of tokens the bucket can hold
    private final int fillRate; // Rate at which tokens are added to the bucket (tokens per second)
     private int tokenInBucket; // Current number of tokens in the bucket
    private Instant lastTimeFillBucket;


    public TokenBucket(int bucketCapacity, int fillRate, int tokenInBucket, Instant lastTimeFillBucket) {
        this.bucketCapacity = bucketCapacity;
        this.fillRate = fillRate;
        this.tokenInBucket = tokenInBucket;
        this.lastTimeFillBucket = lastTimeFillBucket;
    }
    //here will allow the request to go inside the bucket
    public synchronized boolean allowRequest(int tokens) {
        fillBucket();
        log("Tokens available before request: " + tokenInBucket);
        if (tokenInBucket < tokens) {
            log("Request for " + tokens + " tokens REJECTED.");
            return false;
        }
        tokenInBucket -= tokens;
        log("Request for " + tokens + " tokens ACCEPTED. Remaining: " + tokenInBucket);
        return true;
    }
    //here will check before filling the bucket that is bucket is complete empty or full
    private void fillBucket() {
        Instant now = Instant.now();
        double tokensToBeFilled = (now.toEpochMilli() - lastTimeFillBucket.toEpochMilli()) * fillRate / 1000.0;
        log("Token to be filled "+tokensToBeFilled+" bucket capacity :"+bucketCapacity+" tokenBucket :"+tokenInBucket);
        if (tokensToBeFilled > 0) {
            tokenInBucket = (int) Math.min(bucketCapacity, tokenInBucket + tokensToBeFilled);
            log("Filled " + (int) tokensToBeFilled + " tokens. Now available: " + tokenInBucket);
            lastTimeFillBucket = now;
        }
    }
    private void log(String message) {
        System.out.println("[" + Instant.now() + "] " + message);
    }

}
