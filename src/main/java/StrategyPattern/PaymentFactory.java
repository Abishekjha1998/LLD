package StrategyPattern;

public class PaymentFactory {

    public static PaymentService paymentHandler(PaymentMode paymentMode) {
        // Factory method to select strategy
        return switch (paymentMode) {
            case RAZOR_PAY-> new RazorpayPayments();
            case UPI -> new UPIPayment();
            case CREDIT_CARD -> new CreditCardPayment();
            case PAY_PAL -> new PaypalPayment();
            case NET_BANKING -> new NetBanking();
        };

    }
}
