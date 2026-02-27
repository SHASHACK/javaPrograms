package javaHandsOn.paymentProcessingSystem;

import java.util.logging.Logger;

abstract public class PaymentValidation implements PaymentMethod{
    protected final Logger logger = Logger.getLogger(this.getClass().getName());
    public void validate(int amt) {
        if(amt<0){
            logger.info("bad amt");
            throw new IllegalArgumentException("amt less than 0");
        }
    }
}
