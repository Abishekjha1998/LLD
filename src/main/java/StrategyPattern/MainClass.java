package StrategyPattern;

public class MainClass {
    public static void main(String[] args) {
        PaymentServiceImpl paymentService = new PaymentServiceImpl();
        paymentService.payNow(new PaymentDTO(500,PaymentMode.UPI));
        paymentService.payNow(new PaymentDTO(500,PaymentMode.NET_BANKING));
        paymentService.payNow(new PaymentDTO(500,PaymentMode.PAY_PAL));
        paymentService.payNow(new PaymentDTO(500,PaymentMode.RAZOR_PAY));
        paymentService.payNow(new PaymentDTO(0,PaymentMode.CREDIT_CARD));
    }
}
