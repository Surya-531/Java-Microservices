package com.Springboot.order_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Springboot.order_service.ServiceRepo.OrderService;
import com.Springboot.order_service.model.Order;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<Order> placeOrder(@RequestBody Order order)
    {
        return ResponseEntity.ok(orderService.saveOrder(order));
    }
    
    @GetMapping("/getorders")
    public ResponseEntity<List<Order>>getOrders()
    {
        return ResponseEntity.ok(orderService.getAllOrders());
    }
}
