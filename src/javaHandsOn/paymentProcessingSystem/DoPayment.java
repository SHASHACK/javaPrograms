package javaHandsOn.paymentProcessingSystem;

public class DoPayment {
    public static void main(String[] args) {
        int amt  = -20;
        String paymentType = "wallet";
        PaymentMethod pay = (new PaymentFactory(paymentType)).paymentThrough();
        pay.pay(amt);

    }
}
