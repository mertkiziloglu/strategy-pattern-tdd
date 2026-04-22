package com.mert.interview.section06_ecommerce.case03_order_state_machine;

public class IllegalStateTransitionException extends RuntimeException {

    public IllegalStateTransitionException(String message) {
        super(message);
    }
}
