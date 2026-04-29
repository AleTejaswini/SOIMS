package com.soims.SOIMS.entity;

public enum PaymentStatus {

    PENDING,

    SUCCESS,

    FAILED,

    REFUNDED;

    public boolean canTransitionTo(PaymentStatus next) {
        if (next == null || next == this) {
            return false;
        }
        return switch (this) {
            case PENDING  -> next == SUCCESS || next == FAILED;
            case SUCCESS  -> next == REFUNDED;
            case FAILED, REFUNDED -> false;
        };
    }
}
