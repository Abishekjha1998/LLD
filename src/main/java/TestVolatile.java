import java.util.concurrent.atomic.AtomicInteger;

public class TestVolatile {
//    AtomicInteger balance = new AtomicInteger(0);
    static int balance=0;
    public void deposit(int amount) {
//        balance.addAndGet(amount); // thread-safe
        balance+=amount;
    }

    public int getBalance() {
//        return balance.get();
        return balance;
    }

}
