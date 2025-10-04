package ParkingLot.payment;

public interface Payment {
    void validatePayment(double amount);
    PaymentStatus initiatePayment(double amount);
}
