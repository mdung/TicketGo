package com.ticketgo.service;

import com.ticketgo.exception.ResourceNotFoundException;
import com.ticketgo.model.Order;
import com.ticketgo.model.OrderItem;
import com.ticketgo.model.Ticket;
import com.ticketgo.model.TicketType;
import com.ticketgo.model.User;
import com.ticketgo.model.Event;
import com.ticketgo.repository.OrderRepository;
import com.ticketgo.repository.OrderItemRepository;
import com.ticketgo.repository.TicketTypeRepository;
import com.ticketgo.repository.UserRepository;
import com.ticketgo.repository.EventRepository;
import com.ticketgo.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private OrderItemRepository orderItemRepository;
    
    @Autowired
    private TicketTypeRepository ticketTypeRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private EventRepository eventRepository;
    
    @Autowired
    private TicketService ticketService;
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }
    
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }
    
    @Transactional
    public Order createOrder(Long userId, Long eventId, List<OrderItemRequest> items) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        Event event = eventRepository.findById(eventId)
            .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        
        Order order = new Order();
        order.setUser(user);
        order.setEvent(event);
        order.setStatus(Order.OrderStatus.PENDING);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(BigDecimal.ZERO);
        
        order = orderRepository.save(order);
        
        BigDecimal totalAmount = BigDecimal.ZERO;
        
        for (OrderItemRequest itemRequest : items) {
            TicketType ticketType = ticketTypeRepository.findById(itemRequest.getTicketTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket type not found"));
            
            if (ticketType.getAvailableQuantity() < itemRequest.getQuantity()) {
                throw new RuntimeException("Not enough tickets available");
            }
            
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setTicketType(ticketType);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setUnitPrice(ticketType.getPrice());
            orderItem.setSubtotal(ticketType.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity())));
            
            orderItemRepository.save(orderItem);
            totalAmount = totalAmount.add(orderItem.getSubtotal());
            
            // Generate tickets
            for (int i = 0; i < itemRequest.getQuantity(); i++) {
                ticketService.generateTicketForOrder(order.getId(), ticketType.getId());
            }
        }
        
        order.setTotalAmount(totalAmount);
        order.setStatus(Order.OrderStatus.COMPLETED);
        return orderRepository.save(order);
    }
    
    public static class OrderItemRequest {
        private Long ticketTypeId;
        private Integer quantity;
        
        public Long getTicketTypeId() { return ticketTypeId; }
        public void setTicketTypeId(Long ticketTypeId) { this.ticketTypeId = ticketTypeId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }
}

