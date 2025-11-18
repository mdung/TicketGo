package com.ticketgo.util;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class HashGenerator {
    
    public String generateHash(Long ticketId, Long eventId, Long orderId, LocalDateTime purchaseDate) {
        String data = String.format("%d-%d-%d-%s-%s", 
            ticketId, eventId, orderId, purchaseDate.toString(), UUID.randomUUID().toString());
        return DigestUtils.sha256Hex(data);
    }
    
    public boolean verifyHash(String hash, Long ticketId, Long eventId, Long orderId, LocalDateTime purchaseDate) {
        // For verification, we need to check against stored hash in database
        // This method can be used for additional validation
        return hash != null && hash.length() == 64; // SHA-256 produces 64 character hex string
    }
}

