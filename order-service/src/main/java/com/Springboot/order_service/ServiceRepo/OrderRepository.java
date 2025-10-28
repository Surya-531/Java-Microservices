package com.Springboot.order_service.ServiceRepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Springboot.order_service.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
