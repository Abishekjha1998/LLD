package StrategyPattern;

public class PaymentDTO {
    private double amount;
    private PaymentMode paymentMode;

    public PaymentDTO(double amount, PaymentMode paymentMode) {
        this.amount = amount;
        this.paymentMode = paymentMode;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public double getAmount() {
        return amount;
    }
}
