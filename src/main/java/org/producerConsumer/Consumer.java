package org.producerConsumer;

import java.util.logging.Logger;

public class Consumer{
    private final Buffer buffer;

    public Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        while (true){
            try {
                buffer.consumer();
            } catch (InterruptedException e) {
                Logger.getLogger("Exception occur "+e);
            }
        }
    }
}
