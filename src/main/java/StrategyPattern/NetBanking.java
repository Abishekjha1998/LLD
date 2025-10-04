package StrategyPattern;

public class NetBanking implements PaymentService{
    @Override
    public void validatePayment(double amount) {
        if(amount <=0)throw new RuntimeException("Amount must be greater than 0");
    }

    @Override
    public String makePayment(double amount) {
        System.out.println("payment Successful though Net Banking");
        return "Payment Successful";
    }
}
