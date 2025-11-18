package com.ticketgo.controller;

import com.ticketgo.model.Ticket;
import com.ticketgo.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@CrossOrigin(origins = "*")
public class TicketController {
    
    @Autowired
    private TicketService ticketService;
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Ticket>> getTicketsByOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(ticketService.getTicketsByOrderId(orderId));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id) {
        return ResponseEntity.ok(ticketService.getTicketById(id));
    }
    
    @GetMapping("/qr/{qrHash}")
    public ResponseEntity<Ticket> getTicketByQrHash(@PathVariable String qrHash) {
        return ResponseEntity.ok(ticketService.getTicketByQrHash(qrHash));
    }
}

