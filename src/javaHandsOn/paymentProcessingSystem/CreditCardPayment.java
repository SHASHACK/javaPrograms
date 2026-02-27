package javaHandsOn.paymentProcessingSystem;

public class CreditCardPayment extends PaymentValidation{

    public void pay(int payment) {
        logger.info("payment via credit card");
        validate(payment);
        System.out.println("Payment via Credit card");
    }
}
