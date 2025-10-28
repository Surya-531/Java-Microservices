package com.Springboot.order_service.PaymentDTO;

public class Payment {

    private Long id;

    private Long orderId;

    private double amount;

    private String paymentStatus;

    public Payment()
    {
        
    }

    public Payment(double amount, Long id, Long orderId, String paymentStatus) {
        this.amount = amount;
        this.id = id;
        this.orderId = orderId;
        this.paymentStatus = paymentStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "Payment [id=" + id + ", orderId=" + orderId + ", amount=" + amount + ", paymentStatus=" + paymentStatus
                + "]";
    }

}
