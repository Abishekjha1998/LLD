package ParkingLot.payment;

import ParkingLot.payment.paymentMethod.CashPayment;
import ParkingLot.payment.paymentMethod.CreditCardPayment;
import ParkingLot.payment.paymentMethod.UpiPayments;

public class PaymentStrategy {
    public static Payment paymentMethod(PaymentMethod paymentMethod){
        return switch (paymentMethod){
            case CREDIT_CARD -> new CreditCardPayment();
            case CASH -> new CashPayment();
            case UPI -> new UpiPayments();
            default -> throw new RuntimeException("Unsupported Payment Method");
        };
    }
}
