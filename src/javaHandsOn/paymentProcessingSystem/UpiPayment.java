package javaHandsOn.paymentProcessingSystem;

public class UpiPayment extends PaymentValidation{

    public void pay(int payment) {
        logger.info("payment via upi payment");
        validate(payment);
        System.out.println("Payment via UPI");
    }
}
