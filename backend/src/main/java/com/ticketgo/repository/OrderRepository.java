package com.ticketgo.repository;

import com.ticketgo.model.Order;
import com.ticketgo.model.Order.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
    List<Order> findByEventId(Long eventId);
    List<Order> findByStatus(OrderStatus status);
}

