package org.producerConsumer;

import java.util.logging.Logger;

public class Producer {
    private final Buffer buffer;

    public Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            while (true) {
                int random = (int) Math.random() * 100;
                buffer.producer(random);
            }
        } catch (Exception e) {
            Logger.getLogger("Exception Occured while producer : "+e);
        }
    }
}
