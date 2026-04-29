package com.soims.SOIMS.request;

import com.soims.SOIMS.entity.PaymentStatus;

public class PaymentStatusUpdateRequestDTO {

    private PaymentStatus status;

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
