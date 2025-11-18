package com.ticketgo.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ticketgo.dto.request.ValidationRequest;
import com.ticketgo.dto.response.ValidationResponse;
import com.ticketgo.exception.BadRequestException;
import com.ticketgo.exception.ResourceNotFoundException;
import com.ticketgo.model.Ticket;
import com.ticketgo.model.Validation;
import com.ticketgo.model.User;
import com.ticketgo.repository.BlacklistRepository;
import com.ticketgo.repository.TicketRepository;
import com.ticketgo.repository.ValidationRepository;
import com.ticketgo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ValidationService {
    
    @Autowired
    private TicketRepository ticketRepository;
    
    @Autowired
    private ValidationRepository validationRepository;
    
    @Autowired
    private BlacklistRepository blacklistRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Transactional
    public ValidationResponse validateTicket(ValidationRequest request) {
        try {
            // Parse QR code JSON
            JsonNode qrData = objectMapper.readTree(request.getQrCode());
            String hash = qrData.get("hash").asText();
            Long ticketId = qrData.get("ticketId").asLong();
            
            // Find ticket by hash
            Ticket ticket = ticketRepository.findByQrHash(hash)
                .orElseThrow(() -> new BadRequestException("Invalid ticket: Ticket not found"));
            
            // Check if ticket is blacklisted
            if (blacklistRepository.existsByTicketId(ticket.getId())) {
                Validation validation = createValidation(ticket, Validation.ValidationStatus.INVALID, 
                    "Ticket is blacklisted", request);
                validationRepository.save(validation);
                return new ValidationResponse("INVALID", "Ticket is blacklisted", ticket.getId(), 
                    ticket.getTicketType().getEvent().getName(), false);
            }
            
            // Check ticket status
            if (ticket.getStatus() == Ticket.TicketStatus.USED) {
                // Check for duplicate validation
                List<Validation> validValidations = validationRepository.findValidValidationsByTicketId(ticket.getId());
                if (!validValidations.isEmpty()) {
                    Validation validation = createValidation(ticket, Validation.ValidationStatus.DUPLICATE, 
                        "Ticket already used", request);
                    validationRepository.save(validation);
                    return new ValidationResponse("DUPLICATE", "Ticket has already been used", 
                        ticket.getId(), ticket.getTicketType().getEvent().getName(), false);
                }
            }
            
            if (ticket.getStatus() == Ticket.TicketStatus.CANCELLED || 
                ticket.getStatus() == Ticket.TicketStatus.REFUNDED) {
                Validation validation = createValidation(ticket, Validation.ValidationStatus.INVALID, 
                    "Ticket is cancelled/refunded", request);
                validationRepository.save(validation);
                return new ValidationResponse("INVALID", "Ticket is cancelled or refunded", 
                    ticket.getId(), ticket.getTicketType().getEvent().getName(), false);
            }
            
            // Check event date
            LocalDateTime now = LocalDateTime.now();
            if (now.isBefore(ticket.getTicketType().getEvent().getStartDate())) {
                Validation validation = createValidation(ticket, Validation.ValidationStatus.EXPIRED, 
                    "Event has not started yet", request);
                validationRepository.save(validation);
                return new ValidationResponse("EXPIRED", "Event has not started yet", 
                    ticket.getId(), ticket.getTicketType().getEvent().getName(), false);
            }
            
            if (now.isAfter(ticket.getTicketType().getEvent().getEndDate())) {
                Validation validation = createValidation(ticket, Validation.ValidationStatus.EXPIRED, 
                    "Event has ended", request);
                validationRepository.save(validation);
                return new ValidationResponse("EXPIRED", "Event has ended", 
                    ticket.getId(), ticket.getTicketType().getEvent().getName(), false);
            }
            
            // Valid ticket - mark as used
            ticket.setStatus(Ticket.TicketStatus.USED);
            ticket.setUsedDate(LocalDateTime.now());
            ticketRepository.save(ticket);
            
            // Create validation record
            Validation validation = createValidation(ticket, Validation.ValidationStatus.VALID, 
                "Ticket validated successfully", request);
            validationRepository.save(validation);
            
            return new ValidationResponse("VALID", "Ticket validated successfully", 
                ticket.getId(), ticket.getTicketType().getEvent().getName(), true);
                
        } catch (Exception e) {
            throw new BadRequestException("Invalid QR code format: " + e.getMessage());
        }
    }
    
    private Validation createValidation(Ticket ticket, Validation.ValidationStatus status, 
                                       String message, ValidationRequest request) {
        Validation validation = new Validation();
        validation.setTicket(ticket);
        validation.setStatus(status);
        validation.setValidationTime(LocalDateTime.now());
        validation.setLocation(request.getLocation());
        validation.setDeviceInfo(request.getDeviceInfo());
        
        // Get current user if authenticated
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            try {
                User user = userRepository.findByUsername(auth.getName()).orElse(null);
                validation.setValidatedBy(user);
            } catch (Exception e) {
                // Ignore if user not found
            }
        }
        
        return validation;
    }
    
    public List<Validation> getValidationsByTicketId(Long ticketId) {
        return validationRepository.findByTicketId(ticketId);
    }
    
    public List<Validation> getValidationsByEventId(Long eventId) {
        return validationRepository.findByEventId(eventId);
    }
}

