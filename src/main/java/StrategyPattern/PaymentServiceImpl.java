package StrategyPattern;

public class PaymentServiceImpl {

    public void payNow(PaymentDTO paymentDTO) {
        // Get the correct payment handler dynamically
        PaymentService paymentService = PaymentFactory.paymentHandler(paymentDTO.getPaymentMode());

        paymentService.validatePayment(paymentDTO.getAmount());
        paymentService.makePayment(paymentDTO.getAmount());
    }


}

