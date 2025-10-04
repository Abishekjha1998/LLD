public class Testing {
    public static void main(String[] args) throws InterruptedException {

        TestVolatile account = new TestVolatile();

        // Create 10 threads, each depositing 1000
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 10000; j++) {
                    account.deposit(1);
                }
            });
        }

        // Start all threads
        for (Thread t : threads) t.start();

        // Wait for all threads to finish
        for (Thread t : threads) t.join();

        // Final balance
        System.out.println("Final Balance = " + account.getBalance());
    }

}
