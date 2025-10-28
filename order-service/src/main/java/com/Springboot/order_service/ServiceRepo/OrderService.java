package com.Springboot.order_service.ServiceRepo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Springboot.order_service.PaymentDTO.Payment;
import com.Springboot.order_service.model.Order;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    PaymentClient paymentclient;

    public Order saveOrder(Order order)
    {
        order.setStatus("PLACED");
        Order saveorder=orderRepository.save(order);
        Payment payment = new Payment();
        payment.setOrderId(saveorder.getId());
        payment.setAmount(saveorder.getPrice());

        try{
            Payment paymentResponse = paymentclient.makePayment(payment);
            if("SUCCESS".equalsIgnoreCase(paymentResponse.getPaymentStatus()))
            {
                saveorder.setStatus("PAID");
            }
            else{
                saveorder.setStatus("PAYMENT FAILED");
            }
        }catch(Exception e)
        {
            saveorder.setStatus("PAYMENT FAILED");
        }
        return saveorder;
    }

    public List<Order> getAllOrders()
    {
        return orderRepository.findAll();
    }
}
