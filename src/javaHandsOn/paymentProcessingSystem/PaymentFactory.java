package javaHandsOn.paymentProcessingSystem;

public class PaymentFactory {
    String paymentType = "";

    PaymentFactory(String type) {
        this.paymentType = type;
    }
    public PaymentMethod paymentThrough() {
        if(paymentType.equals("upi")) {
            return new UpiPayment();
        } else if(paymentType.equals("credit")) {
            return new CreditCardPayment();
        } else if(paymentType.equals("wallet")) {
            return new WalletPayment();
        } else {
            return null;
        }
    }
}
