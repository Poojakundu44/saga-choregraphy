package org.example.events;

public class PaymentCompleted {

    private String orderId;
    private boolean success;

    public PaymentCompleted() {
    }

    public PaymentCompleted( String orderId , boolean success) {
        this.success = success;
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
