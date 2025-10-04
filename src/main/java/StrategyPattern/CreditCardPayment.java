package StrategyPattern;

public class CreditCardPayment implements PaymentService {
    @Override
    public void validatePayment(double amount) {
        if (amount <= 0) throw new RuntimeException("Amount must be gerated than 0");
    }

    @Override
    public String makePayment(double amount) {
        System.out.println("payment Successful though Credit Card");
        return "Payment Successful";
    }
}
