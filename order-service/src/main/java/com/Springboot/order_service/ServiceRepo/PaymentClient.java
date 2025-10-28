package com.Springboot.order_service.ServiceRepo;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.Springboot.order_service.PaymentDTO.Payment;

@FeignClient(name="payment-service")
public interface PaymentClient {

    @PostMapping("/payment/makepayments")
    public Payment makePayment(@RequestBody Payment payment);



}
