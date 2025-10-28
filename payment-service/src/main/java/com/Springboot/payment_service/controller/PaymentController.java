package com.Springboot.payment_service.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Springboot.payment_service.model.Payment;
import com.Springboot.payment_service.paymentservice.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/makepayments")
    public Payment makePayment(@RequestBody Payment payment)
    {
        payment.setPaymentStatus("SUCCESS");
        return  paymentService.dopayment(payment);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<Payment> getByOrder(@PathVariable Long orderId)
    {
        return ResponseEntity.ok(paymentService.getPaymentByOrderID(orderId));
    }

    @GetMapping("/getpayments")
    public ResponseEntity<List<Payment>> all()
    {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }


}
