package com.Springboot.payment_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="payments")
public class Payment {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    
    private Long id;

    private Long orderId;
    
    private String paymentMode;

    private double amount;

    private String paymentStatus;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderid() {
        return orderId;
    }

    public void setOrderid(Long orderid) {
        this.orderId = orderid;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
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
        return "Payment [id=" + id + ", orderid=" + orderId + ", paymentMode=" + paymentMode + ", amount=" + amount
                + ", paymentStatus=" + paymentStatus + "]";
    }

    public Payment(Long orderid, String paymentMode, double amount, String paymentStatus) {
        super();
        this.orderId = orderid;
        this.paymentMode = paymentMode;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }



}
