package com.Springboot.payment_service.paymentservice;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Springboot.payment_service.model.Payment;
import com.Springboot.payment_service.repository.PaymentRepository;

@Service
public class PaymentService {

    private PaymentRepository paymentrepository;

    public Payment dopayment(Payment payment)
    {
        payment.setPaymentStatus("SUCCESS");
        return paymentrepository.save(payment);
    }

    public Payment getPaymentByOrderID(long orderId)
    {
        return paymentrepository.findByOrderId(orderId);
    }

    public List<Payment> getAllPayments()
    {
        return paymentrepository.findAll();
    }

}