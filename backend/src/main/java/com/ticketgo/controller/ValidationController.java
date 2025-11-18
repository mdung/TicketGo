package com.ticketgo.controller;

import com.ticketgo.dto.request.ValidationRequest;
import com.ticketgo.dto.response.ValidationResponse;
import com.ticketgo.model.Validation;
import com.ticketgo.service.ValidationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/validation")
@CrossOrigin(origins = "*")
public class ValidationController {
    
    @Autowired
    private ValidationService validationService;
    
    @PostMapping("/scan")
    public ResponseEntity<ValidationResponse> validateTicket(@Valid @RequestBody ValidationRequest request) {
        ValidationResponse response = validationService.validateTicket(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<List<Validation>> getValidationsByTicket(@PathVariable Long ticketId) {
        return ResponseEntity.ok(validationService.getValidationsByTicketId(ticketId));
    }
    
    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<Validation>> getValidationsByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(validationService.getValidationsByEventId(eventId));
    }
}

