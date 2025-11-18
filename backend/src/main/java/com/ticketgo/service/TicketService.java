package com.ticketgo.service;

import com.ticketgo.exception.ResourceNotFoundException;
import com.ticketgo.model.Ticket;
import com.ticketgo.model.TicketType;
import com.ticketgo.model.Order;
import com.ticketgo.repository.TicketRepository;
import com.ticketgo.repository.TicketTypeRepository;
import com.ticketgo.repository.OrderRepository;
import com.ticketgo.util.HashGenerator;
import com.ticketgo.util.QRCodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketService {
    
    @Autowired
    private TicketRepository ticketRepository;
    
    @Autowired
    private TicketTypeRepository ticketTypeRepository;
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private HashGenerator hashGenerator;
    
    @Autowired
    private QRCodeGenerator qrCodeGenerator;
    
    public List<Ticket> getTicketsByOrderId(Long orderId) {
        return ticketRepository.findByOrderId(orderId);
    }
    
    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));
    }
    
    public Ticket getTicketByQrHash(String qrHash) {
        return ticketRepository.findByQrHash(qrHash)
            .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
    }
    
    @Transactional
    public Ticket generateTicketForOrder(Long orderId, Long ticketTypeId) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        
        TicketType ticketType = ticketTypeRepository.findById(ticketTypeId)
            .orElseThrow(() -> new ResourceNotFoundException("Ticket type not found"));
        
        // Check availability
        if (ticketType.getAvailableQuantity() <= 0) {
            throw new RuntimeException("No tickets available for this type");
        }
        
        // Create ticket
        Ticket ticket = new Ticket();
        ticket.setTicketType(ticketType);
        ticket.setOrder(order);
        ticket.setStatus(Ticket.TicketStatus.SOLD);
        ticket.setPurchaseDate(LocalDateTime.now());
        
        // Generate hash
        String hash = hashGenerator.generateHash(
            null, // Will be set after save
            ticketType.getEvent().getId(),
            orderId,
            ticket.getPurchaseDate()
        );
        
        ticket = ticketRepository.save(ticket);
        
        // Update hash with ticket ID
        hash = hashGenerator.generateHash(
            ticket.getId(),
            ticketType.getEvent().getId(),
            orderId,
            ticket.getPurchaseDate()
        );
        ticket.setQrHash(hash);
        
        // Generate QR code text
        String qrCodeText = qrCodeGenerator.generateQRCodeText(
            ticket.getId(),
            ticketType.getEvent().getId(),
            orderId,
            hash
        );
        ticket.setQrCode(qrCodeText);
        
        // Update available quantity
        ticketType.setAvailableQuantity(ticketType.getAvailableQuantity() - 1);
        ticketTypeRepository.save(ticketType);
        
        return ticketRepository.save(ticket);
    }
}

