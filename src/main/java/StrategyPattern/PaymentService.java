package StrategyPattern;

public interface PaymentService {
     void validatePayment(double amount);
     String makePayment(double amount);

}
