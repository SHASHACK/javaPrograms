package javaHandsOn.paymentProcessingSystem;

public class WalletPayment extends PaymentValidation{

    public void pay(int payment) {
        logger.info("payment via wallet payment");
        validate(payment);
        System.out.println("Payment via Wallet");
    }
}
