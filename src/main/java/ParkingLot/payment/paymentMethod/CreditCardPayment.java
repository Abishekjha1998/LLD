package ParkingLot.payment.paymentMethod;

import ParkingLot.payment.Payment;
import ParkingLot.payment.PaymentStatus;

public class CreditCardPayment implements Payment {
    @Override
    public void validatePayment(double amount) {
        if (amount <= 0) throw new RuntimeException("Invalid Amount");

    }

    @Override
    public PaymentStatus initiatePayment(double amount) {
        System.out.println("Processing credit card payment of: " + amount);
        return PaymentStatus.SUCCESS;
    }
}
